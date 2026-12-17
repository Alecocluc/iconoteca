package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HourglassDisabled: ImageVector
    get() {
        if (_HourglassDisabled != null) {
            return _HourglassDisabled!!
        }
        _HourglassDisabled = ImageVector.Builder(
            name = "HourglassDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(812f, 897.09f)
                lineTo(794f, 880f)
                lineTo(190f, 880f)
                quadTo(177.25f, 880f, 168.63f, 871.32f)
                quadTo(160f, 862.65f, 160f, 849.82f)
                quadTo(160f, 837f, 168.63f, 828.5f)
                quadTo(177.25f, 820f, 190f, 820f)
                lineTo(248f, 820f)
                lineTo(248f, 693f)
                quadTo(248f, 623f, 288.5f, 564.5f)
                quadTo(329f, 506f, 394f, 480f)
                quadTo(353f, 463f, 317.5f, 429f)
                quadTo(282f, 395f, 264f, 350f)
                lineTo(47f, 133f)
                quadTo(38f, 123.93f, 38f, 111.47f)
                quadTo(38f, 99f, 47.05f, 90f)
                quadTo(56.11f, 81f, 68.55f, 81f)
                quadTo(81f, 81f, 90f, 90f)
                lineTo(855f, 855f)
                quadTo(864f, 864f, 864f, 876f)
                quadTo(864f, 888f, 854.95f, 897f)
                quadTo(845.89f, 906f, 833.45f, 906f)
                quadTo(821f, 906f, 812f, 897.09f)
                close()
                moveTo(652f, 140f)
                lineTo(238f, 140f)
                quadTo(223f, 140f, 215.5f, 130.68f)
                quadTo(208f, 121.36f, 208f, 110.18f)
                quadTo(208f, 99f, 215.5f, 89.5f)
                quadTo(223f, 80f, 238f, 80f)
                lineTo(770f, 80f)
                quadTo(782.75f, 80f, 791.38f, 88.68f)
                quadTo(800f, 97.35f, 800f, 110.18f)
                quadTo(800f, 123f, 791.38f, 131.5f)
                quadTo(782.75f, 140f, 770f, 140f)
                lineTo(712f, 140f)
                lineTo(712f, 266f)
                quadTo(712f, 330f, 678.5f, 384.5f)
                quadTo(645f, 439f, 589f, 469f)
                quadTo(579f, 474f, 569.5f, 468.5f)
                quadTo(560f, 463f, 555f, 452f)
                quadTo(550f, 441f, 553f, 430f)
                quadTo(556f, 419f, 566f, 413f)
                quadTo(604f, 390f, 628f, 351f)
                quadTo(652f, 312f, 652f, 266f)
                lineTo(652f, 140f)
                close()
                moveTo(308f, 820f)
                lineTo(652f, 820f)
                lineTo(652f, 738f)
                lineTo(441f, 527f)
                quadTo(384f, 541f, 346f, 587.5f)
                quadTo(308f, 634f, 308f, 693f)
                lineTo(308f, 820f)
                close()
                moveTo(712f, 820f)
                lineTo(734f, 820f)
                lineTo(712f, 798f)
                lineTo(712f, 820f)
                close()
            }
        }.build()
        return _HourglassDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassDisabled: ImageVector? = null
