# 运行测试
mvn clean test

# 打包
mvn package

# 执行
java -cp target/exam-string-reducer-1.0.0.jar com.example.reducer.Main stage1 aabcccbbad
java -cp target/exam-string-reducer-1.0.0.jar com.example.reducer.Main stage2 aabcccbbad
