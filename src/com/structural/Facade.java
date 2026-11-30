package com.structural;

/**
 * The Facade design pattern is a structural pattern that provides a single, simplified interface to a complex subsystem of classes,
 * libraries, or frameworks. Instead of forcing the client code to interact with dozens of moving parts in a specific order,
 * a facade wraps those interactions behind one easy-to-use class
 */
public class Facade {

    public static void main(String[] args) {
        VideoPublishingFacade facade = new VideoPublishingFacade();
        String videoUrl = facade.publishVideo("my_video.mp4", "1080p", "channel123", "My Awesome Video");
        System.out.println("Video published at: " + videoUrl);
    }
}

class VideoValidator {
    public boolean validateFormat(String fileName) {
        System.out.println("Validating video format for: " + fileName);
        return fileName.endsWith(".mp4") || fileName.endsWith(".mov");
    }
}

class VideoTranscoder {
    public String transcode(String fileName, String resolution) {
        System.out.println("Transcoding " + fileName + " to " + resolution + "...");
        return "encoded_" + resolution + "_" + fileName;
    }
}

class ThumbnailGenerator {
    public String generateThumbnail(String fileName) {
        System.out.println("Extracting high-res thumbnail from: " + fileName);
        return fileName + "_thumb.jpg";
    }
}

class CdnUploader {
    public String upload(String videoFile, String thumbnailFile) {
        System.out.println("Uploading " + videoFile + " and " + thumbnailFile + " to CDN...");
        return "https://example.com" + videoFile;
    }
}

class NotificationService {
    public void notifySubscribers(String channelId, String videoTitle, String url) {
        System.out.println("Notifying subscribers of channel [" + channelId + "]: '" + videoTitle + "' is live at " + url);
    }
}

class VideoPublishingFacade {
    private final VideoValidator validator;
    private final VideoTranscoder transcoder;
    private final ThumbnailGenerator thumbnailGenerator;
    private final CdnUploader cdnUploader;
    private final NotificationService notificationService;

    public VideoPublishingFacade() {
        this.validator = new VideoValidator();
        this.transcoder = new VideoTranscoder();
        this.thumbnailGenerator = new ThumbnailGenerator();
        this.cdnUploader = new CdnUploader();
        this.notificationService = new NotificationService();
    }

    public String publishVideo(String fileName, String resolution, String channelId, String videoTitle) {
        if (!validator.validateFormat(fileName)) {
            System.out.println("Invalid video format. Only .mp4 and .mov are supported.");
            throw new IllegalArgumentException("Invalid video format. Only .mp4 and .mov are supported.");
        }

        String transcodedFile = transcoder.transcode(fileName, resolution);
        String thumbnailFile = thumbnailGenerator.generateThumbnail(transcodedFile);
        String url = cdnUploader.upload(transcodedFile, thumbnailFile);
        notificationService.notifySubscribers(channelId, videoTitle, url);

        return url;
    }

}
