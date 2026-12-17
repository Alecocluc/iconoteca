package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Soundbar: ImageVector
    get() {
        if (_Soundbar != null) {
            return _Soundbar!!
        }
        _Soundbar = ImageVector.Builder(
            name = "Soundbar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 508f)
                lineTo(510f, 508f)
                lineTo(510f, 366f)
                lineTo(450f, 366f)
                lineTo(450f, 508f)
                close()
                moveTo(203f, 760f)
                lineTo(203f, 700f)
                lineTo(345f, 700f)
                lineTo(345f, 760f)
                lineTo(203f, 760f)
                close()
                moveTo(614f, 760f)
                lineTo(614f, 700f)
                lineTo(756f, 700f)
                lineTo(756f, 760f)
                lineTo(614f, 760f)
                close()
                moveTo(274f, 508f)
                quadTo(304f, 508f, 324.5f, 487.2f)
                quadTo(345f, 466.41f, 345f, 437.2f)
                quadTo(345f, 408f, 324.5f, 387f)
                quadTo(304f, 366f, 274.5f, 366f)
                quadTo(245f, 366f, 224f, 386.8f)
                quadTo(203f, 407.59f, 203f, 436.8f)
                quadTo(203f, 466f, 223.86f, 487f)
                quadTo(244.71f, 508f, 274f, 508f)
                close()
                moveTo(685f, 508f)
                quadTo(715f, 508f, 735.5f, 487.2f)
                quadTo(756f, 466.41f, 756f, 437.2f)
                quadTo(756f, 408f, 735.5f, 387f)
                quadTo(715f, 366f, 685.5f, 366f)
                quadTo(656f, 366f, 635f, 386.8f)
                quadTo(614f, 407.59f, 614f, 436.8f)
                quadTo(614f, 466f, 634.86f, 487f)
                quadTo(655.71f, 508f, 685f, 508f)
                close()
                moveTo(140f, 634f)
                quadTo(116f, 634f, 98f, 616f)
                quadTo(80f, 598f, 80f, 574f)
                lineTo(80f, 300f)
                quadTo(80f, 276f, 98f, 258f)
                quadTo(116f, 240f, 140f, 240f)
                lineTo(820f, 240f)
                quadTo(844f, 240f, 862f, 258f)
                quadTo(880f, 276f, 880f, 300f)
                lineTo(880f, 574f)
                quadTo(880f, 598f, 862f, 616f)
                quadTo(844f, 634f, 820f, 634f)
                lineTo(140f, 634f)
                close()
                moveTo(140f, 574f)
                lineTo(820f, 574f)
                lineTo(820f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 574f)
                close()
                moveTo(480f, 437f)
                close()
            }
        }.build()
        return _Soundbar!!
    }

@Suppress("ObjectPropertyName")
private var _Soundbar: ImageVector? = null
