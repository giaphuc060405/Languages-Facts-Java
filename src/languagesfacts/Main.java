void main() {
    try {
        List<Languages> languages = new LanguagesRepository().getLanguages();
        Menu menu = new Menu(languages);
        menu.renderWelcomeScreen();
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
}
