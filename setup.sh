for i in {2015..2022}; do
    mkdir "$i";
    cd "$i";
    for dir in {1..25}; do
        mkdir "$dir";
        cd "$dir";
        touch "input${dir}.txt";
        touch "input${dir}.txt";
        cd ..;
    done;
    cd ..;
done;

mkdir "2023";
cd "2023";
for dir in {1..14}; do
    mkdir "$dir";
    cd "$dir";
    touch "input${dir}.txt";
    touch "input${dir}.txt";
    cd ..;
done;
cd ..;

mkdir "2024";
cd "2024";
for dir in {1..25}; do
    mkdir "$dir";
    cd "$dir";
    touch "input${dir}.txt";
    touch "input${dir}.txt";
    cd ..;
done;
cd ..;

for i in {2015..2026}; do
    mkdir "$i";
    cd "$i";
    for dir in {1..12}; do
        mkdir "$dir";
        cd "$dir";
        touch "input${dir}.txt";
        touch "input${dir}.txt";
        cd ..;
    done;
    cd ..;
done;

