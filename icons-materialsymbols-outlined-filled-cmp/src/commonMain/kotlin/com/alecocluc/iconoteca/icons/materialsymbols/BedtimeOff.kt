package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BedtimeOff: ImageVector
    get() {
        if (_BedtimeOff != null) {
            return _BedtimeOff!!
        }
        _BedtimeOff = ImageVector.Builder(
            name = "BedtimeOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(751f, 778f)
                lineTo(182f, 209f)
                quadTo(226f, 160f, 283.5f, 126.5f)
                quadTo(341f, 93f, 410f, 80f)
                quadTo(392f, 178f, 421f, 272.5f)
                quadTo(450f, 367f, 521f, 438f)
                quadTo(592f, 509f, 686.5f, 538.5f)
                quadTo(781f, 568f, 880f, 550f)
                quadTo(867f, 619f, 833.5f, 676.5f)
                quadTo(800f, 734f, 751f, 778f)
                close()
                moveTo(757f, 956f)
                lineTo(647f, 846f)
                quadTo(609f, 863f, 568.5f, 871.5f)
                quadTo(528f, 880f, 484f, 880f)
                quadTo(400f, 880f, 326.5f, 848f)
                quadTo(253f, 816f, 198.5f, 761.5f)
                quadTo(144f, 707f, 112f, 633.5f)
                quadTo(80f, 560f, 80f, 476f)
                quadTo(80f, 432f, 88.5f, 391.5f)
                quadTo(97f, 351f, 114f, 313f)
                lineTo(5f, 204f)
                lineTo(48f, 161f)
                lineTo(800f, 913f)
                lineTo(757f, 956f)
                close()
            }
        }.build()
        return _BedtimeOff!!
    }

@Suppress("ObjectPropertyName")
private var _BedtimeOff: ImageVector? = null
