int main() {
    char op[] = "ON ";
    int value = 26;
    char cmd[50];

    int res = format_command(op, value, cmd);

    printf("%d: %s\n", res, cmd);

    char op2[] = "aaa";
    res = format_command(op2, value, cmd);
    printf("%d: %s\n", res, cmd);

    return 0;
}

