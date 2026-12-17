package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BedtimeOff: ImageVector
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
                moveTo(523f, 436f)
                quadTo(586f, 499f, 668f, 529.5f)
                quadTo(750f, 560f, 838f, 554f)
                quadTo(855f, 552f, 865f, 567f)
                quadTo(875f, 582f, 869f, 599f)
                quadTo(854f, 643f, 831f, 681.5f)
                quadTo(808f, 720f, 778f, 752f)
                quadTo(767f, 763f, 751.5f, 763f)
                quadTo(736f, 763f, 725f, 752f)
                lineTo(208f, 235f)
                quadTo(197f, 224f, 197f, 208.5f)
                quadTo(197f, 193f, 208f, 182f)
                quadTo(242f, 150f, 281f, 127f)
                quadTo(320f, 104f, 363f, 90f)
                quadTo(380f, 85f, 394f, 95f)
                quadTo(408f, 105f, 407f, 122f)
                quadTo(403f, 214f, 433f, 295f)
                quadTo(463f, 376f, 523f, 436f)
                close()
                moveTo(737f, 934f)
                lineTo(647f, 846f)
                quadTo(609f, 863f, 568f, 871.5f)
                quadTo(527f, 880f, 484f, 880f)
                quadTo(400f, 880f, 326.5f, 848f)
                quadTo(253f, 816f, 198.5f, 761.5f)
                quadTo(144f, 707f, 112f, 633.5f)
                quadTo(80f, 560f, 80f, 476f)
                quadTo(80f, 433f, 88.5f, 392f)
                quadTo(97f, 351f, 114f, 313f)
                lineTo(27f, 226f)
                quadTo(18f, 217f, 18f, 204f)
                quadTo(18f, 191f, 27f, 182f)
                quadTo(36f, 173f, 49f, 173f)
                quadTo(62f, 173f, 71f, 182f)
                lineTo(779f, 892f)
                quadTo(788f, 901f, 788f, 913f)
                quadTo(788f, 925f, 779f, 934f)
                quadTo(770f, 943f, 758f, 943f)
                quadTo(746f, 943f, 737f, 934f)
                close()
            }
        }.build()
        return _BedtimeOff!!
    }

@Suppress("ObjectPropertyName")
private var _BedtimeOff: ImageVector? = null
