@RestController
@RequestMapping("/api/admin/videos")
@PreAuthorize("hasRole('ADMIN')")
public class AdminVideoController {

    private final VideoService videoService;

    public AdminVideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @PostMapping
    public Video create(@RequestBody Video video) {
        return videoService.create(video);
    }

    @PutMapping("/{id}")
    public Video update(@PathVariable Long id, @RequestBody Video video) {
        return videoService.update(id, video);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        videoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
