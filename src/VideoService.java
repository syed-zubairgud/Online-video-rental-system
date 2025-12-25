@Service
public class VideoService {

    private final VideoRepository videoRepository;

    public VideoService(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    public List<Video> getAllVideos() {
        return videoRepository.findAll();
    }

    public Video create(Video video) {
        return videoRepository.save(video);
    }

    public Video update(Long id, Video video) {
        Video existing = videoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Video not found"));
        existing.setTitle(video.getTitle());
        existing.setDirector(video.getDirector());
        existing.setGenre(video.getGenre());
        return videoRepository.save(existing);
    }

    public void delete(Long id) {
        videoRepository.deleteById(id);
    }
}
