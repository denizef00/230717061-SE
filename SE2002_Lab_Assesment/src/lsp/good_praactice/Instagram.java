public class Instagram extends SocialMedia implements StoryFeature{

    public void chat() { System.out.println("Chatting..."); }

    @Override
    public void postStory() {
        System.out.println("Story posted!");
    }
}
