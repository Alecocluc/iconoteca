package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PrintAdd: ImageVector
    get() {
        if (_PrintAdd != null) {
            return _PrintAdd!!
        }
        _PrintAdd = ImageVector.Builder(
            name = "PrintAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242f, 840f)
                lineTo(242f, 664f)
                lineTo(80f, 664f)
                lineTo(80f, 418f)
                quadTo(80f, 372.95f, 110.5f, 342.47f)
                quadTo(141f, 312f, 186f, 312f)
                lineTo(774f, 312f)
                quadTo(819.05f, 312f, 849.53f, 342.47f)
                quadTo(880f, 372.95f, 880f, 418f)
                lineTo(880f, 505f)
                quadTo(854f, 488f, 825f, 479.5f)
                quadTo(796f, 471f, 764f, 471f)
                quadTo(703f, 471f, 651.5f, 502.5f)
                quadTo(600f, 534f, 572f, 588f)
                lineTo(302f, 588f)
                lineTo(302f, 780f)
                lineTo(569f, 780f)
                quadTo(577f, 797f, 587.5f, 812f)
                quadTo(598f, 827f, 612f, 840f)
                lineTo(242f, 840f)
                close()
                moveTo(242f, 282f)
                lineTo(242f, 120f)
                lineTo(718f, 120f)
                lineTo(718f, 282f)
                lineTo(242f, 282f)
                close()
                moveTo(732f, 837f)
                lineTo(732f, 717f)
                lineTo(612f, 717f)
                lineTo(612f, 657f)
                lineTo(732f, 657f)
                lineTo(732f, 537f)
                lineTo(792f, 537f)
                lineTo(792f, 657f)
                lineTo(912f, 657f)
                lineTo(912f, 717f)
                lineTo(792f, 717f)
                lineTo(792f, 837f)
                lineTo(732f, 837f)
                close()
            }
        }.build()
        return _PrintAdd!!
    }

@Suppress("ObjectPropertyName")
private var _PrintAdd: ImageVector? = null
