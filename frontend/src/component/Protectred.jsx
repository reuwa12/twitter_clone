function ProtectedRoute({ children }) {
  const { isAuthenticated, loading } = useAuthStore();

  if (loading) return <Loading />;
  if (!isAuthenticated) return <Navigate to="/login" />;

  return children;
}

<Route
  path="/"
  element={
    <ProtectedRoute>
      <Home />
    </ProtectedRoute>
  }
/>;
