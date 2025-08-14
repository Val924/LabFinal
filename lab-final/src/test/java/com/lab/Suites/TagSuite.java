package com.lab.Suites;

import org.junit.platform.suite.api.IncludeTags;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectPackages("com.lab")
@IncludeTags({"regression", "smoke"})
public class TagSuite {
}