/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.liferay.osb.patcher.util;

import com.liferay.osb.patcher.configuration.PatcherConfiguration;
import com.liferay.osb.patcher.model.PatcherBuild;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.configuration.module.configuration.ConfigurationProviderUtil;
import com.liferay.portal.kernel.test.util.RandomTestUtil;
import com.liferay.portal.test.rule.LiferayUnitTestRule;

import org.junit.Assert;
import org.junit.ClassRule;
import org.junit.Rule;
import org.junit.Test;

import org.mockito.MockedStatic;
import org.mockito.Mockito;

/**
 * @author Michael Prigge
 */
public class PatcherBuildUtilTest {

	@ClassRule
	@Rule
	public static final LiferayUnitTestRule liferayUnitTestRule =
		LiferayUnitTestRule.INSTANCE;

	@Test
	public void testGetDownloadPathPreservesFileNameWithoutHotfixSegment() {
		Assert.assertEquals(
			"liferay/liferay-dxp-2024.q1.0.zip",
			PatcherBuildUtil.getDownloadPath(
				"liferay/liferay-dxp-2024.q1.0.zip"));
	}

	@Test
	public void testGetDownloadPathStripsHotfixSegment() {
		Assert.assertEquals(
			"liferay/liferay-dxp-2024.q1.0.zip",
			PatcherBuildUtil.getDownloadPath(
				"liferay/hotfix/liferay-dxp-2024.q1.0.zip"));
	}

	@Test
	public void testGetDownloadPathWhenFileNameIsBlank() {
		Assert.assertEquals(
			StringPool.BLANK,
			PatcherBuildUtil.getDownloadPath(StringPool.BLANK));
	}

	@Test
	public void testGetDownloadPathWhenFileNameIsNull() {
		Assert.assertEquals(
			StringPool.BLANK, PatcherBuildUtil.getDownloadPath(null));
	}

	@Test
	public void testGetDownloadURL() throws Exception {
		try (MockedStatic<ConfigurationProviderUtil>
				configurationProviderUtilMockedStatic = Mockito.mockStatic(
					ConfigurationProviderUtil.class)) {

			PatcherBuild patcherBuild = Mockito.mock(PatcherBuild.class);

			PatcherConfiguration patcherConfiguration = Mockito.mock(
				PatcherConfiguration.class);

			Mockito.when(
				patcherConfiguration.patcherBuildDownloadURL()
			).thenReturn(
				"https://liferay.com/downloads"
			);

			long companyId = RandomTestUtil.randomLong();

			configurationProviderUtilMockedStatic.when(
				() -> ConfigurationProviderUtil.getCompanyConfiguration(
					PatcherConfiguration.class, companyId)
			).thenReturn(
				patcherConfiguration
			);

			Mockito.when(
				patcherBuild.getCompanyId()
			).thenReturn(
				companyId
			);

			Mockito.when(
				patcherBuild.getFileName()
			).thenReturn(
				"liferay/hotfix/liferay-dxp.zip"
			);

			Assert.assertEquals(
				"https://liferay.com/downloads/liferay/liferay-dxp.zip",
				PatcherBuildUtil.getDownloadURL(patcherBuild));

			Mockito.when(
				patcherConfiguration.patcherBuildDownloadURL()
			).thenReturn(
				"ftp://liferay.com/downloads"
			);

			Assert.assertEquals(
				"/liferay/liferay-dxp.zip",
				PatcherBuildUtil.getDownloadURL(patcherBuild));
		}
	}

}