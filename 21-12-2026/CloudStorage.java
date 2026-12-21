
abstract class CloudFile {

    static final double MAX_FILE_SIZE = 1000;

    double storageSize;

    CloudFile(double storageSize) {
        this.storageSize = storageSize;
    }

    void validateFile() {
        if (storageSize <= MAX_FILE_SIZE) {
            System.out.println("File Validation Successful");
        } else {
            System.out.println("File Size Exceeded");
        }
    }

    abstract double calculateCost();
}

class ImageFile extends CloudFile {

    ImageFile(double storageSize) {
        super(storageSize);
    }

    double calculateCost() {
        return storageSize * 2;
    }
}

class VideoFile extends CloudFile {

    VideoFile(double storageSize) {
        super(storageSize);
    }

    double calculateCost() {
        return storageSize * 5;
    }
}

class DocumentFile extends CloudFile {

    DocumentFile(double storageSize) {
        super(storageSize);
    }

    double calculateCost() {
        return storageSize * 1;
    }
}

public class CloudStorage {
    public static void main(String[] args) {

        ImageFile image = new ImageFile(100);
        VideoFile video = new VideoFile(200);
        DocumentFile document = new DocumentFile(50);

        System.out.println("IMAGE FILE");
        image.validateFile();
        System.out.println("Storage Cost: " + image.calculateCost());

        System.out.println();

        System.out.println("VIDEO FILE");
        video.validateFile();
        System.out.println("Storage Cost: " + video.calculateCost());

        System.out.println();

        System.out.println("DOCUMENT FILE");
        document.validateFile();
        System.out.println("Storage Cost: " + document.calculateCost());
    }
}
