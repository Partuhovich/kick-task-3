package org.partapp.threadsapp.reader;

import org.partapp.threadsapp.exeption.CustomException;

public interface TextReader {
  String readLines(String filePath) throws CustomException, org.partapp.threadsapp.exeption.CustomException;
}
