int main(){
    printf("hello");
}



// 1. Preprocessing only
// gcc -E day2-1.c -o day2-1.i

// 2: Compile to Assembly
// gcc -S day2-1.i -o day2-1.s

// 3. Assemble to Object File
// gcc -c day2-1.s -o day2-1.o

// 4. Link to Create Executable
// gcc day2-1.o -o day2-1.out

// | Step          | GCC Command Example       | Input File | Output File | Extension |
// | ------------- | ------------------------- | ---------- | ----------- | --------- |
// | Preprocessing | `gcc -E file.c -o file.i` | file.c     | file.i      | `.i`      |
// | Compilation   | `gcc -S file.i -o file.s` | file.i     | file.s      | `.s`      |
// | Assembly      | `gcc -c file.s -o file.o` | file.s     | file.o      | `.o`      |
// | Linking       | `gcc file.o -o file.out`  | file.o     | file.out    | `.out`    |

