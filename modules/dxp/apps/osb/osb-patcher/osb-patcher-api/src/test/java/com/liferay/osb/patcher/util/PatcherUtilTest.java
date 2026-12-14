/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.liferay.osb.patcher.util;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.test.rule.LiferayUnitTestRule;

import org.junit.Assert;
import org.junit.ClassRule;
import org.junit.Rule;
import org.junit.Test;

/**
 * @author Brian Wulbern
 */
public class PatcherUtilTest {

	@ClassRule
	@Rule
	public static final LiferayUnitTestRule liferayUnitTestRule =
		LiferayUnitTestRule.INSTANCE;

	@Test
	public void testGetWebURL() {
		Assert.assertEquals(
			StringPool.BLANK, PatcherUtil.getWebURL(" https://liferay.com"));
		Assert.assertEquals(
			StringPool.BLANK, PatcherUtil.getWebURL("//liferay.com"));
		Assert.assertEquals(
			"HTTPS://liferay.com",
			PatcherUtil.getWebURL("HTTPS://liferay.com"));
		Assert.assertEquals(
			StringPool.BLANK, PatcherUtil.getWebURL("ftp://liferay.com"));
		Assert.assertEquals(
			"http://liferay.com", PatcherUtil.getWebURL("http://liferay.com"));
		Assert.assertEquals(
			"https://liferay.com",
			PatcherUtil.getWebURL("https://liferay.com"));
		Assert.assertEquals(
			StringPool.BLANK, PatcherUtil.getWebURL("liferay.com"));
		Assert.assertEquals(
			StringPool.BLANK, PatcherUtil.getWebURL("mailto:test@liferay.com"));
		Assert.assertEquals(
			StringPool.BLANK, PatcherUtil.getWebURL(StringPool.BLANK));
		Assert.assertEquals(StringPool.BLANK, PatcherUtil.getWebURL(null));
	}

}