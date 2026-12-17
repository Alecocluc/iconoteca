package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SquareFoot: ImageVector
    get() {
        if (_SquareFoot != null) {
            return _SquareFoot!!
        }
        _SquareFoot = ImageVector.Builder(
            name = "SquareFoot",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 840f)
                quadTo(167f, 840f, 143.5f, 816.5f)
                quadTo(120f, 793f, 120f, 760f)
                lineTo(120f, 221f)
                quadTo(120f, 184f, 154.5f, 170f)
                quadTo(189f, 156f, 216f, 183f)
                lineTo(261f, 228f)
                lineTo(219f, 270f)
                lineTo(246f, 297f)
                lineTo(288f, 255f)
                lineTo(405f, 372f)
                lineTo(363f, 414f)
                lineTo(390f, 441f)
                lineTo(432f, 399f)
                lineTo(550f, 517f)
                lineTo(508f, 559f)
                lineTo(535f, 586f)
                lineTo(577f, 544f)
                lineTo(694f, 661f)
                lineTo(652f, 703f)
                lineTo(679f, 730f)
                lineTo(721f, 688f)
                lineTo(766f, 733f)
                quadTo(796f, 763f, 781f, 801.5f)
                quadTo(766f, 840f, 726f, 840f)
                lineTo(200f, 840f)
                close()
                moveTo(200f, 760f)
                lineTo(663f, 760f)
                lineTo(200f, 297f)
                lineTo(200f, 760f)
                close()
            }
        }.build()
        return _SquareFoot!!
    }

@Suppress("ObjectPropertyName")
private var _SquareFoot: ImageVector? = null
