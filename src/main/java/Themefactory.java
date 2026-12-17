interface Themefactory {
    Button createButton();
    Checkbox createCheckbox();
}

class Lightfactory implements Themefactory {
    @Override
    public Button createButton() {
        return new lightbutton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new lightcheckbox();
    }
} //
class Darkfactory implements Themefactory {
    @Override
    public Checkbox createCheckbox() {
        return new darkcheckbox();
    }

    @Override
    public Button createButton() {
        return new darkbutton();
    }
}