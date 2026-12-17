package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DesktopAccessDisabled: ImageVector
    get() {
        if (_DesktopAccessDisabled != null) {
            return _DesktopAccessDisabled!!
        }
        _DesktopAccessDisabled = ImageVector.Builder(
            name = "DesktopAccessDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 120f)
                lineTo(200f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                lineTo(595f, 660f)
                lineTo(49f, 115f)
                quadTo(40f, 106f, 40.5f, 93.5f)
                quadTo(41f, 81f, 50f, 72f)
                quadTo(59f, 63f, 71f, 63f)
                quadTo(83f, 63f, 92f, 72f)
                lineTo(840f, 819f)
                quadTo(849f, 828f, 849f, 840f)
                quadTo(849f, 852f, 840f, 861f)
                quadTo(831f, 870f, 818.5f, 870f)
                quadTo(806f, 870f, 797f, 861f)
                lineTo(655f, 720f)
                lineTo(540f, 720f)
                lineTo(540f, 820f)
                lineTo(596f, 820f)
                quadTo(608.75f, 820f, 617.38f, 828.68f)
                quadTo(626f, 837.35f, 626f, 850.18f)
                quadTo(626f, 863f, 617.38f, 871.5f)
                quadTo(608.75f, 880f, 596f, 880f)
                lineTo(364f, 880f)
                quadTo(351.25f, 880f, 342.63f, 871.32f)
                quadTo(334f, 862.65f, 334f, 849.82f)
                quadTo(334f, 837f, 342.63f, 828.5f)
                quadTo(351.25f, 820f, 364f, 820f)
                lineTo(420f, 820f)
                lineTo(420f, 720f)
                lineTo(140f, 720f)
                quadTo(116f, 720f, 98f, 702f)
                quadTo(80f, 684f, 80f, 660f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98.5f, 138f)
                quadTo(117f, 120f, 140f, 120f)
                close()
                moveTo(881f, 180f)
                lineTo(881f, 654f)
                quadTo(881f, 669f, 871.68f, 676.5f)
                quadTo(862.36f, 684f, 851.18f, 684f)
                quadTo(840f, 684f, 830.5f, 676.32f)
                quadTo(821f, 668.63f, 821f, 654f)
                lineTo(821f, 180f)
                lineTo(326f, 180f)
                quadTo(311f, 180f, 303.5f, 170.68f)
                quadTo(296f, 161.36f, 296f, 150.18f)
                quadTo(296f, 139f, 303.5f, 129.5f)
                quadTo(311f, 120f, 326f, 120f)
                lineTo(821f, 120f)
                quadTo(844f, 120f, 862.5f, 138.5f)
                quadTo(881f, 157f, 881f, 180f)
                close()
                moveTo(553f, 448f)
                close()
                moveTo(368f, 433f)
                close()
            }
        }.build()
        return _DesktopAccessDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopAccessDisabled: ImageVector? = null
