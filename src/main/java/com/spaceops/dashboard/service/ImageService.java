package com.spaceops.dashboard.service;

import com.spaceops.dashboard.model.GalleryImage;
import com.spaceops.dashboard.repository.GalleryImageRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@Service
public class ImageService {
    
    private static final Logger logger = LoggerFactory.getLogger(ImageService.class);
    
    private final GalleryImageRepository galleryImageRepository;
    private final RestTemplate restTemplate;
    
    @Value("${nasa.api.key}")
    private String nasaApiKey;
    
    @Value("${nasa.apod.url}")
    private String apodUrl;
    
    @Value("${nasa.images.url}")
    private String nasaImagesUrl;
    
    public ImageService(GalleryImageRepository galleryImageRepository) {
        this.galleryImageRepository = galleryImageRepository;
        this.restTemplate = new RestTemplate();
    }
    
    /**
     * Fetch NASA Astronomy Picture of the Day
     */
    public void fetchAPOD() {
        try {
            logger.info("Fetching NASA APOD...");
            
            String url = apodUrl + "?api_key=" + nasaApiKey + "&count=10";
            List<Map<String, Object>> apodList = restTemplate.getForObject(url, List.class);
            
            if (apodList != null) {
                int newImages = 0;
                for (Map<String, Object> apod : apodList) {
                    String date = (String) apod.get("date");
                    String externalId = "APOD_" + date;
                    
                    if (galleryImageRepository.existsByExternalId(externalId)) {
                        continue;
                    }
                    
                    String mediaType = (String) apod.get("media_type");
                    if (!"image".equals(mediaType)) {
                        continue; // Skip videos for now
                    }
                    
                    GalleryImage image = new GalleryImage();
                    image.setExternalId(externalId);
                    image.setTitle((String) apod.get("title"));
                    image.setDescription((String) apod.get("explanation"));
                    image.setImageUrl((String) apod.get("url"));
                    image.setHdImageUrl((String) apod.get("hdurl"));
                    image.setSource("NASA_APOD");
                    image.setMediaType(mediaType);
                    
                    try {
                        LocalDate captureDate = LocalDate.parse(date);
                        image.setCaptureDate(captureDate.atStartOfDay());
                    } catch (Exception e) {
                        image.setCaptureDate(LocalDateTime.now());
                    }
                    
                    galleryImageRepository.save(image);
                    newImages++;
                }
                
                logger.info("Successfully fetched and stored {} new APOD images", newImages);
            }
            
        } catch (Exception e) {
            logger.error("Error fetching APOD: {}", e.getMessage(), e);
        }
    }
    
    /**
     * Fetch images from NASA Image Library
     */
    public void fetchNASAImages() {
        try {
            logger.info("Fetching NASA Image Library...");
            
            String[] searchTerms = {"galaxy", "nebula", "planet", "mars", "moon", "astronaut", "space station"};
            
            for (String term : searchTerms) {
                String url = nasaImagesUrl + "?q=" + term + "&media_type=image";
                Map<String, Object> response = restTemplate.getForObject(url, Map.class);
                
                if (response != null && response.containsKey("collection")) {
                    Map<String, Object> collection = (Map<String, Object>) response.get("collection");
                    List<Map<String, Object>> items = (List<Map<String, Object>>) collection.get("items");
                    
                    if (items == null || items.isEmpty()) continue;
                    
                    int count = 0;
                    for (Map<String, Object> item : items) {
                        if (count >= 5) break; // Limit to 5 images per search term
                        
                        List<Map<String, Object>> dataList = (List<Map<String, Object>>) item.get("data");
                        if (dataList == null || dataList.isEmpty()) continue;
                        
                        Map<String, Object> data = dataList.get(0);
                        String nasaId = (String) data.get("nasa_id");
                        String externalId = "NASA_" + nasaId;
                        
                        if (galleryImageRepository.existsByExternalId(externalId)) {
                            continue;
                        }
                        
                        List<Map<String, Object>> links = (List<Map<String, Object>>) item.get("links");
                        if (links == null || links.isEmpty()) continue;
                        
                        String imageUrl = (String) links.get(0).get("href");
                        
                        GalleryImage image = new GalleryImage();
                        image.setExternalId(externalId);
                        image.setTitle((String) data.get("title"));
                        image.setDescription((String) data.get("description"));
                        image.setImageUrl(imageUrl);
                        image.setSource("NASA_IMAGE_LIBRARY");
                        image.setMediaType("image");
                        
                        String dateCreated = (String) data.get("date_created");
                        if (dateCreated != null) {
                            try {
                                LocalDateTime captureDate = LocalDateTime.parse(dateCreated, DateTimeFormatter.ISO_DATE_TIME);
                                image.setCaptureDate(captureDate);
                            } catch (Exception e) {
                                image.setCaptureDate(LocalDateTime.now());
                            }
                        } else {
                            image.setCaptureDate(LocalDateTime.now());
                        }
                        
                        galleryImageRepository.save(image);
                        count++;
                    }
                }
            }
            
            logger.info("Successfully fetched NASA Image Library");
            
        } catch (Exception e) {
            logger.error("Error fetching NASA images: {}", e.getMessage(), e);
        }
    }
    
    /**
     * Get all gallery images
     */
    public List<GalleryImage> getAllImages() {
        return galleryImageRepository.findAllByOrderByCaptureDateDesc();
    }
    
    /**
     * Get images by source
     */
    public List<GalleryImage> getImagesBySource(String source) {
        return galleryImageRepository.findBySourceOrderByCaptureDateDesc(source);
    }
    
    /**
     * Get today's APOD
     */
    public GalleryImage getTodayAPOD() {
        String today = LocalDate.now().toString();
        String externalId = "APOD_" + today;
        return galleryImageRepository.findByExternalId(externalId).orElse(null);
    }
}
