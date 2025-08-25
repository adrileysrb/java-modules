COMPILAR CLASSES JAVA

PARA CLASSES COMPILADAS ANTERIORMENTE:
para uma classe simples intitulada "Main" e sem estar em nenhum pacote, basta somente executar:
```bash
javac Main.java
```
Caso não esteja na pasta que a classe vai ser compilada é necessário especificar o caminho completo:

```bash
javac src/Main.java
```

caso essa classe tenha dependa de outras classes, é necessário especificar o caminho dessas outras classe. Não precisa ser o caminho qualificado, pois sera considerado o valor do "import". Ex: a classe esta dentro de src/com.util com o nome de Util, o classpath vai ser src e o resto o compilador descobre, pois o import na classe Main estaria "import com.util.Util" então ele já sabe que a classe está dentro da pasta src/com/util com o nome de Util.java.
```bash
javac -classpath src src/Main.java
```

Seguindo o exemplo anterior, se o terminal estivesse dentro da pasta src, não seria necessário especificar o classpath, o compilador é capaz de indentificar todas as dependencias pela informação continda no import dentro da classe Main. Ele procuraria pelas estruturas definidas no import "import com.util.Util" uma classe com o nome de "Util" dentro da pasta com/util.

```bash
javac Main.java
```

as seguintes variações são correspondentes para fornecer a informação do classpath:
```bash
-classpath
--class-path
-cp
```

informar o classpath quando o compilador é capaz de encontrar as depedências (como citado anteriormente) não é um problema, o compilador somente considererará a informação com um adicional que não é necessário, e executará o comando sem erro.

PARA CLASSES QUE NÃO FORAM COMPILADAS:
a flag sourcepath segue o mesmo raciocinio da flag classpath

as variações para sourcepath são:
```bash
-sourcepath
--sourcepath
```

FALTA: COMO USAR CLASSPATH E SOUCEPATH COM MULTIPLOS PARÂMETROS

é possivel executar um arquivo .java sem compilar, mas é necessário que o compilador consiga encontrar todas as dependências sozinho.
```bash
java Main.java
```

EXECUTANDO ARQUIVOS COMPILADOS
```bash
java Main
```
"Main" seria o pacote+nome da classe. Nesse exemplo é uma classe que não tem pacote, por isso fica somente o "Main", mas se fosse uma classe dentro do pacote com.example seria:
```bash
java com.example.Main
```

para executar pode ser necessário utilizar a flag do classpath quando a classe "Main" citada no exemplo, necessite de outras classes compiladas para sua execução, em cenário em que o compilador consegue indentificar as dependências, não é necessário.
```bash
java -cp bin com.example.Main
```

CRIAR JAR

```bash
jar cfe ismar2.jar com.company.Main -C bin . 
```

A ordem dos caracteres em "cfe" é a mesma ordem dos parâmetros.

A versão com as flags "longas" é a seguinte:
```bash
jar --create --file ismar2.jar --main-class com.company.Main -C bin . 
```

c é para criar o jar
f é para especificar o nome do jar. Se não passar F, o valor da criação do jar não é colocado em arquivo e é imprimido no terminal com um retorno.
e é para especificar qual classe é a de execução, para quando o jar é utilizado executando ao invez de ser utilizado como fonte de classes em outra aplicação.
v também poderia ser utilizado para exibir os logs da criação. onde:
    in seria o tamanho em bytes antes de colocar no jar.
    out seria o tamanho de bytes no jar apos a compressão
    deflated seria a porcentagem de compressão. O quanto reduziu em porcentagem o tamanho do arquivo após a compressão para criar o jar.
    OBS: é possível utilizar 0 para desabilitar a compressão durante a criação.
    jar vcef0 ismar.jar com.company.Main -C bin .

FALTA: EXECUTANDO JARs

COMPILANDO MODULOS
Para compilar modulos é necessário que haja um arquivo "module-info.java". Esse arquivo vai especificar o nivel de acesso dos pacotes, mesmo que os pacotes tenham somente classes publicas e quais pacotes aquele modulo precisa. Há outras keys que são utilizadas, garantido mais controle em situações como permissão à reflection ou especificar somente um modulo que pode utilizar determinado pacote. O modulo nada mais é do que um "pacote de pacotes".

Comandos que são utilizados: requires, exports, to, open, opens

para compilar um módulo é igual ao compilar classes .java, com a diferença que o arquivo "module-info.java" também é passado.
```bash
javac com/example/foo2/module-info.java com/example/foo2/Main.java
```

existe a flag -p para especificar o local onde estão os outros modulos, caso haja dependências. A versão longa é --module-path.

durante a compilação é possível usar a flag -d <name> para especificar o destino dos arquivos compilados.

```bash
javac -d modules_bin/module.util  modules/com/company2/util/*.java
```

```bash
javac -d modules_bin/module.foo -p modules_bin/module.util modules/com/company2/foo/*.java
```

