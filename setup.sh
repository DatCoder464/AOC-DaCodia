create_file() {
    mkdir "$1";
    cd "$1";
    touch "Day${1}.java";
    echo "import java.util.Scanner;" >> "Day${1}.java";
    echo "import java.io.File;\n" >> "Day${1}.java";
    echo "public class Day${1} {" >> "Day${1}.java";
    echo "  public static void main(String[] args) throws Exception {" >> "Day${1}.java";
    echo "      File file = new File(\"input${1}.txt\");" >> "Day${1}.java";
    echo "      Scanner sc = new Scanner(file);" >> "Day${1}.java";
    echo "  }" >> "Day${1}.java";
    echo "}" >> "Day${1}.java";
    touch "input${1}.txt";
    cd ..;
}

for i in {2015..2022}; do
    mkdir "$i";
    cd "$i";
    for dir in {1..25}; do
        create_file "$dir";
    done;
    cd ..;
done;

mkdir "2023";
cd "2023";
for dir in {1..14}; do
    create_file "$dir";
done;
cd ..;

mkdir "2024";
cd "2024";
for dir in {1..25}; do
    create_file "$dir";
done;
cd ..;

for i in {2025..2025}; do
    mkdir "$i";
    cd "$i";
    for dir in {1..12}; do
        create_file "$dir";
    done;
    cd ..;
done;

