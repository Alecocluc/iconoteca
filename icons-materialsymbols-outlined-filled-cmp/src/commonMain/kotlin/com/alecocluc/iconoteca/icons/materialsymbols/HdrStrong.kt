package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HdrStrong: ImageVector
    get() {
        if (_HdrStrong != null) {
            return _HdrStrong!!
        }
        _HdrStrong = ImageVector.Builder(
            name = "HdrStrong",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(185f, 630f)
                quadTo(124f, 630f, 82f, 588f)
                quadTo(40f, 546f, 40f, 485f)
                quadTo(40f, 423f, 82f, 381.5f)
                quadTo(124f, 340f, 185f, 340f)
                quadTo(247f, 340f, 288.5f, 381.5f)
                quadTo(330f, 423f, 330f, 485f)
                quadTo(330f, 546f, 288.5f, 588f)
                quadTo(247f, 630f, 185f, 630f)
                close()
                moveTo(247f, 547f)
                quadTo(270f, 524f, 270f, 485f)
                quadTo(270f, 446f, 247f, 423f)
                quadTo(224f, 400f, 185f, 400f)
                quadTo(146f, 400f, 123f, 423f)
                quadTo(100f, 446f, 100f, 485f)
                quadTo(100f, 524f, 123f, 547f)
                quadTo(146f, 570f, 185f, 570f)
                quadTo(224f, 570f, 247f, 547f)
                close()
                moveTo(510.5f, 649.5f)
                quadTo(440f, 579f, 440f, 480f)
                quadTo(440f, 381f, 510.5f, 310.5f)
                quadTo(581f, 240f, 680f, 240f)
                quadTo(779f, 240f, 849.5f, 310.5f)
                quadTo(920f, 381f, 920f, 480f)
                quadTo(920f, 579f, 849.5f, 649.5f)
                quadTo(779f, 720f, 680f, 720f)
                quadTo(581f, 720f, 510.5f, 649.5f)
                close()
            }
        }.build()
        return _HdrStrong!!
    }

@Suppress("ObjectPropertyName")
private var _HdrStrong: ImageVector? = null
