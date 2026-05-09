package com.blogapp;

import com.blogapp.dto.*;
import com.blogapp.exception.ResourceNotFoundException;
import com.blogapp.model.*;
import com.blogapp.repository.*;
import com.blogapp.service.PostService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PostServiceTest {

    @Mock private PostRepository postRepository;
    @Mock private UserRepository userRepository;
    @Mock private CategoryRepository categoryRepository;

    @InjectMocks private PostService postService;

    private User testUser;
    private Post testPost;

    @BeforeEach
    void setUp() {
        testUser = User.builder().id(1L).name("Test User").email("test@example.com").build();
        testPost = Post.builder().id(1L).title("Test Post").content("Test Content").author(testUser).build();
    }

    @Test
    void createPost_Success() {
        PostRequest request = new PostRequest("Test Post", "Content", null, null);
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(testUser));
        when(postRepository.save(any(Post.class))).thenReturn(testPost);

        PostResponse response = postService.createPost(request, "test@example.com");

        assertThat(response.getTitle()).isEqualTo("Test Post");
        verify(postRepository, times(1)).save(any(Post.class));
    }

    @Test
    void getPostById_NotFound_ThrowsException() {
        when(postRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> postService.getPostById(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Post not found");
    }

    @Test
    void getAllPosts_ReturnsPaginatedResults() {
        Pageable pageable = PageRequest.of(0, 10, Sort.by("createdAt").descending());
        Page<Post> postPage = new PageImpl<>(java.util.List.of(testPost));
        when(postRepository.findAll(any(Pageable.class))).thenReturn(postPage);

        Page<PostResponse> result = postService.getAllPosts(0, 10);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getTitle()).isEqualTo("Test Post");
    }
}
