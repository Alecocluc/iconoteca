package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DesktopAccessDisabled: ImageVector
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
                lineTo(140f, 206f)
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
                quadTo(609f, 820f, 617.5f, 828.5f)
                quadTo(626f, 837f, 626f, 850f)
                quadTo(626f, 863f, 617.5f, 871.5f)
                quadTo(609f, 880f, 596f, 880f)
                lineTo(364f, 880f)
                quadTo(351f, 880f, 342.5f, 871.5f)
                quadTo(334f, 863f, 334f, 850f)
                quadTo(334f, 837f, 342.5f, 828.5f)
                quadTo(351f, 820f, 364f, 820f)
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
                lineTo(881f, 703f)
                quadTo(881f, 713f, 875.5f, 720f)
                quadTo(870f, 727f, 862f, 730f)
                quadTo(854f, 733f, 845.5f, 732f)
                quadTo(837f, 731f, 830f, 724f)
                lineTo(276f, 171f)
                quadTo(269f, 164f, 268f, 155.5f)
                quadTo(267f, 147f, 270f, 139f)
                quadTo(273f, 131f, 280.5f, 125.5f)
                quadTo(288f, 120f, 298f, 120f)
                lineTo(821f, 120f)
                quadTo(844f, 120f, 862.5f, 138.5f)
                quadTo(881f, 157f, 881f, 180f)
                close()
            }
        }.build()
        return _DesktopAccessDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopAccessDisabled: ImageVector? = null
