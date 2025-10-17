const postService = {
  getPosts: () => api.get("/api/posts"),
  createPost: (postData) => api.post("/api/posts", postData),
  deletePost: (id) => api.delete(`/api/posts/${id}`),
};
