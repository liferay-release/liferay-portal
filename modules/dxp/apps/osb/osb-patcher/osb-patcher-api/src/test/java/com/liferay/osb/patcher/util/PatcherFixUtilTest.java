/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.liferay.osb.patcher.util;

import com.liferay.osb.patcher.configuration.PatcherConfiguration;
import com.liferay.osb.patcher.model.PatcherFix;
import com.liferay.osb.patcher.model.PatcherProjectVersion;
import com.liferay.osb.patcher.service.PatcherFixLocalServiceUtil;
import com.liferay.osb.patcher.service.PatcherProjectVersionLocalServiceUtil;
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
 * @author Brian Wulbern
 */
public class PatcherFixUtilTest {

	@ClassRule
	@Rule
	public static final LiferayUnitTestRule liferayUnitTestRule =
		LiferayUnitTestRule.INSTANCE;

	@Test
	public void testGetPatcherFixGitHubURL() throws Exception {
		try (MockedStatic<ConfigurationProviderUtil>
				configurationProviderUtilMockedStatic = Mockito.mockStatic(
					ConfigurationProviderUtil.class);
			MockedStatic<PatcherFixLocalServiceUtil>
				patcherFixLocalServiceUtilMockedStatic = Mockito.mockStatic(
					PatcherFixLocalServiceUtil.class);
			MockedStatic<PatcherProjectVersionLocalServiceUtil>
				patcherProjectVersionLocalServiceUtilMockedStatic =
					Mockito.mockStatic(
						PatcherProjectVersionLocalServiceUtil.class)) {

			PatcherFix patcherFix = Mockito.mock(PatcherFix.class);

			PatcherConfiguration patcherConfiguration = Mockito.mock(
				PatcherConfiguration.class);

			Mockito.when(
				patcherConfiguration.patcherGitTagPrefix()
			).thenReturn(
				"fix-"
			);

			long companyId = RandomTestUtil.randomLong();

			configurationProviderUtilMockedStatic.when(
				() -> ConfigurationProviderUtil.getCompanyConfiguration(
					PatcherConfiguration.class, companyId)
			).thenReturn(
				patcherConfiguration
			);

			PatcherProjectVersion patcherProjectVersion = Mockito.mock(
				PatcherProjectVersion.class);

			Mockito.when(
				patcherProjectVersion.getCommittish()
			).thenReturn(
				"7.4.x"
			);

			Mockito.when(
				patcherProjectVersion.getRepositoryName()
			).thenReturn(
				"liferay-portal-ee"
			);

			long patcherProjectVersionId = RandomTestUtil.randomLong();

			patcherProjectVersionLocalServiceUtilMockedStatic.when(
				() ->
					PatcherProjectVersionLocalServiceUtil.
						getPatcherProjectVersion(patcherProjectVersionId)
			).thenReturn(
				patcherProjectVersion
			);

			Mockito.when(
				patcherFix.getCompanyId()
			).thenReturn(
				companyId
			);

			long patcherFixId = RandomTestUtil.randomLong();

			Mockito.when(
				patcherFix.getPatcherFixId()
			).thenReturn(
				patcherFixId
			);

			Mockito.when(
				patcherFix.getPatcherProjectVersionId()
			).thenReturn(
				patcherProjectVersionId
			);

			patcherFixLocalServiceUtilMockedStatic.when(
				() -> PatcherFixLocalServiceUtil.fetchPatcherFix(patcherFixId)
			).thenReturn(
				patcherFix
			);

			Mockito.when(
				patcherConfiguration.githubURL()
			).thenReturn(
				"https://github.com/liferay"
			);

			Assert.assertEquals(
				"https://github.com/liferay/liferay-portal-ee/compare" +
					"/7.4.x...fix-" + patcherFixId,
				PatcherFixUtil.getPatcherFixGitHubURL(patcherFixId));

			Mockito.when(
				patcherConfiguration.githubURL()
			).thenReturn(
				"ftp://github.com/liferay"
			);

			Assert.assertEquals(
				"/liferay-portal-ee/compare/7.4.x...fix-" + patcherFixId,
				PatcherFixUtil.getPatcherFixGitHubURL(patcherFixId));
		}
	}

}