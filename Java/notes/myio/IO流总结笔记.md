# IO流


## 1. 字节流

字节流以 `InputStream` 和 `OutputStream` 为基类，适合处理**图片、视频、音频、压缩包**等二进制文件。

### 常用类
- `FileInputStream`
- `FileOutputStream`

### 常用方法
- `read()`：一次读一个字节，返回 `int`
- `read(byte[] bytes)`：一次读一组字节
- `write(int b)`：写一个字节
- `write(byte[] bytes)`：写一个字节数组

### 示例要点
- `BysStreamDemo1`：`FileOutputStream` 写入单个字节。
- `BysStreamDemo2`：用 `byte[]` 批量写入。
- `BysStreamDemo3`：`new FileOutputStream("a.txt", true)` 表示**追加写入**。
- `ByteStreamDemo1/2`：从文件中读取字节并转成字符输出。
- `ByteStreamDemo3`：用字节流复制图片。
- `ByteStreamDemo4/5/6`：用缓冲字节数组提高复制效率。

### 结论
- 复制非文本文件，优先用字节流。
- `read()` 读到末尾会返回 `-1`。

## 2. 字符流

字符流以 `Reader` 和 `Writer` 为基类，专门处理**文本文件**。

### 常用类
- `FileReader`
- `FileWriter`

### 常用方法
- `read()`：一次读一个字符
- `read(char[] chars)`：一次读多个字符
- `write(int c)`：写一个字符
- `write(char[] chars)`：写字符数组

### 示例要点
- `CharStreamDemo1`：一个字符一个字符地读。
- `CharStreamDemo2`：用 `char[]` 提高读取效率。
- `CharStreamDemo3`：`FileWriter("c.txt", true)` 追加写入文本。
- `CharStreamDemo5`：递归复制文件夹，文件内容仍然用字节流复制。

### 结论
- 文本内容用字符流更方便。
- 如果要复制整个目录，文件夹递归遍历，文件内容按文件类型选择流。

## 3. 转换流

转换流解决的是**字节和字符之间的桥接**，核心是处理编码问题。

### 常用类
- `InputStreamReader`
- `OutputStreamWriter`

### 示例要点
- `ConvertStream1`：`InputStreamReader(new FileInputStream("b1.txt"), "GBK")`，指定编码读取。
- `ConvertStream2`：用 `FileReader(..., Charset.forName("GBK"))` 和 `FileWriter(..., Charset.forName("UTF-8"))` 做编码转换。
- `ConvertStream3`：`BufferedReader(new InputStreamReader(..., GBK))`，结合缓冲流按行读取。

### 结论
- 文件编码不一致时，先用转换流把字节转成正确字符。
- 读乱码，优先检查编码是否匹配。

## 4. 缓冲流

缓冲流是在普通流外面再包一层，提升读写效率。

### 常用类
- `BufferedInputStream`
- `BufferedOutputStream`
- `BufferedReader`
- `BufferedWriter`

### 示例要点
- `BufferedStream1`：用缓冲字节流复制文件。
- `BufferedStream2`：`BufferedReader.readLine()` 按行读取文本。
- `Test1`：读取多行文本后排序，再写回文件，`BufferedWriter.newLine()` 用来换行。

### 结论
- 大文件复制、逐行处理文本，缓冲流更合适。
- `BufferedReader.readLine()` 读取不到换行符，适合按行处理。

## 5. 对象流 / 序列化

对象流用于把 Java 对象直接写入文件，或从文件中反序列化出来。

### 常用类
- `ObjectOutputStream`
- `ObjectInputStream`

### 示例要点
- `ObjectStreamDemo1`：把 `Student` 对象写入 `c.txt`。
- `ObjectStreamDemo2`：从 `c.txt` 读取对象并输出。

### 注意
- 对象类必须实现 `Serializable`。
- 建议加 `serialVersionUID`。
- `transient` 修饰的字段不会被序列化。

## 6. 常见规律

1. `InputStream` / `Reader` 负责读。
2. `OutputStream` / `Writer` 负责写。
3. `byte[]` / `char[]` 批量操作比单个读写快。
4. 文本文件优先字符流，二进制文件优先字节流。
5. 编码不一致时，用转换流。
6. 频繁读写时，用缓冲流。
7. 想保存对象时，用对象流。

## 7. 这组代码里的几个易错点

- 有些 `main` 方法写成了 `static void main`，标准写法应是 `public static void main(String[] args)`。
- `CharStreamDemo3`、`BufferedStream1` 里有些字符串显示乱码，通常是文件编码和编辑器编码不一致导致。
- `ByteStreamDemo1` 里 `new FileOutputStream(new File(""))` 路径是空的，实际运行时需要改成有效文件名。
- `ByteStreamDemo4` 里读取 `byte[]` 后，转字符串时应结合实际长度使用 `new String(bytes, 0, len)`，避免把数组中未填满的部分也打印出来。

## 8. 补充知识点

### 先记住这几个动作
- `close()`：关闭流，释放资源；流用完一定要关。
- `flush()`：刷新缓冲区，把还没真正写出去的数据推到文件里。
- `try-with-resources`：自动关闭流，写 IO 代码时最省心。



### `File` 类也很重要
- `File` 不是文件内容流，而是文件和目录路径的抽象。
- 常见用途：判断文件是否存在、创建文件夹、删除文件、遍历目录。
- 常见方法：`exists()`、`isFile()`、`isDirectory()`、`mkdir()`、`mkdirs()`、`listFiles()`、`delete()`。

### 字符集再补一句
- `UTF-8` 是常见默认选择，`GBK` 是中文环境里很常见的旧编码。
- 读写时编码必须一致，不一致就会乱码。

### 对象流再补一句
- 序列化后文件里存的是对象数据，不是可读文本。
- 反序列化时，`Student` 类名、字段结构变化太大，可能导致读取失败。
- `static` 字段不会参与序列化，和 `transient` 类似都不会被写入对象流。

### 再记一个边界
- `read()` 返回 `-1` 表示读到末尾。
- `BufferedReader.readLine()` 读不到换行符，适合按行处理，不适合保留原始换行。

## 9. 结合这套示例再补几条

### `CharStreamDemo4`
- `read()` 返回的是 `int`，读到字符后可以再强转成 `char`。
- 这种写法适合看单个字符的 ASCII / Unicode 值。

### `ConvertStream2`
- 这个示例体现了“读写编码不同，先转字符再落盘”的思路。
- 用 `char[]` 读取时，写回也要结合实际长度，通常写成 `fw.write(chars, 0, len)`。
- 如果直接 `fw.write(chars)`，可能把数组里没填满的内容也写进去。

### `Test1`
- 这个示例的核心不是 IO 本身，而是“按行读出后先处理，再写回”。
- `readLine()` 读到的是一整行字符串，适合做排序、过滤、去重这类文本处理。
- `newLine()` 比直接写 `\n` 更稳，跨平台更统一。

### `Student`
- `Serializable` 是标记接口，没有抽象方法。
- `serialVersionUID` 最好自己手动写，避免类改动后反序列化报版本不一致。
- 只要对象里有不想保存的字段，就可以用 `transient`。

### 再补一个常用细节
- 字符流和缓冲流用完后，通常先关外层流，再关内层流；但如果用 `try-with-resources`，就不用自己手动区分顺序了。

## 10. 其他常见 IO 类

### 打印流
- `PrintStream`
- `PrintWriter`

### 特点
- 可以方便地输出各种类型的数据。
- `println()` 会自动换行。
- `PrintWriter` 更常用于文本输出，`PrintStream` 更常用于标准输出。

### 适合场景
- 打印日志。
- 输出调试信息。
- 快速拼接文本内容。

### 数据流
- `DataInputStream`
- `DataOutputStream`

### 特点
- 可以直接读写基本数据类型。
- 支持 `int`、`double`、`boolean` 等。
- 写出去的是二进制数据，不是可读文本。
- 读写顺序必须一致，否则容易读错。

### 适合场景
- 保存结构化二进制数据。
- 需要精确还原基本类型值。

### 随机访问流
- `RandomAccessFile`

### 特点
- 可以指定位置读写。
- 常用方法：`seek()`、`read()`、`write()`
- 既能读又能写。

### 适合场景
- 断点续传。
- 按位置修改文件内容。

### 属性集合
- `Properties`

### 常用方法
- `load()`：读取属性文件。
- `store()`：把属性写回文件。
- `getProperty()`：根据键获取值。
- `setProperty()`：设置键值对。

### 适合场景
- 配置文件。
- 简单键值对保存。

## 11. 重要边界再补几条

### `flush()` 和 `close()` 的区别
- `flush()` 只刷新缓冲区，不一定关闭流。
- `close()` 会先刷新，再关闭流。
- 对 `BufferedWriter`、`PrintWriter` 这类带缓冲的流尤其重要。

### 追加写和覆盖写
- 不传第二个参数或传 `false`，一般表示覆盖写。
- 传 `true`，表示追加写。
- 追加写适合日志、记录文件。

### `newLine()` 和 `\n`
- `newLine()` 更适合跨平台。
- 直接写 `\n` 大多数时候也能用，但不如 `newLine()` 稳妥。

### `File` 和流
- `File` 只负责路径和文件状态，不负责读写文件内容。
- 真正读写文件内容，还是要靠流。

## 12. 常考点整理

1. 字节流和字符流的区别。
2. 为什么文本文件推荐用字符流。
3. `read()` 返回 `-1` 表示什么。
4. 缓冲流为什么比普通流快。
5. `flush()` 和 `close()` 的区别。
6. `Serializable`、`transient`、`serialVersionUID` 分别干什么。
7. 什么情况下要用转换流。
8. 为什么 `BufferedReader.readLine()` 读不到换行符。

## 13. 最后压成一句话

- 读写二进制文件用字节流，读写文本文件用字符流。
- 编码不一致用转换流，频繁读写用缓冲流。
- 想保存对象用对象流，想写基本类型用数据流。
- 想按位置操作文件用随机访问流，想输出更方便就用打印流。
