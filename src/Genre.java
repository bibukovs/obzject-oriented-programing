public enum Genre {
        ROCK("рок"), POP("поп"), JAZZ("джаз"), ELECTRONIC("електроніка");

        private final String title;

        Genre(String title) {
            this.title = title;
        }

        public String getTitle() {
            return title;
        }

}
