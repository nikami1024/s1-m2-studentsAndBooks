public enum StudentGroups {
    VF155("ВФ155"),
    BB130("ББ130"),
    TS242("ТЦ242"),
    IG408("ИГ408"),
    FREE("Свободный слушатель");

    private final String groupName;

    StudentGroups(String groupName) {
        this.groupName = groupName;
    }

    public String getGroupName() {
        return groupName;
    }
}
