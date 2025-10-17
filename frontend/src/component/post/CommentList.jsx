const [posts, setPosts] = useState([]);
const [page, setPage] = useState(0);
const [hasMore, setHasMore] = useState(true);

const loadMorePosts = async () => {
  const newPosts = await postService.getPosts(page, 10);
  setPosts([...posts, ...newPosts]);
  setPage(page + 1);
  setHasMore(newPosts.length === 10);
};

useEffect(() => {
  const observer = new IntersectionObserver((entries) => {
    if (entries[0].isIntersecting && hasMore) {
      loadMorePosts();
    }
  });
  observer.observe(bottomRef.current);
}, []);
