const userService = {
  getProfile: (userId) => api.get(`/api/users/${userId}`),
  updateProfile: (data) => api.put("/api/users/profile", data),
  uploadProfileImage: (formData) =>
    api.post("/api/users/profile/image", formData, {
      headers: { "Content-Type": "multipart/form-data" },
    }),
};
