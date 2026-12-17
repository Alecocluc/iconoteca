package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PrintConnect: ImageVector
    get() {
        if (_PrintConnect != null) {
            return _PrintConnect!!
        }
        _PrintConnect = ImageVector.Builder(
            name = "PrintConnect",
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
                quadTo(80f, 373f, 110.5f, 342.5f)
                quadTo(141f, 312f, 186f, 312f)
                lineTo(774f, 312f)
                quadTo(819f, 312f, 849.5f, 342.5f)
                quadTo(880f, 373f, 880f, 418f)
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
                moveTo(718f, 793f)
                lineTo(618f, 694f)
                lineTo(661f, 652f)
                lineTo(718f, 708f)
                lineTo(859f, 567f)
                lineTo(902f, 609f)
                lineTo(718f, 793f)
                close()
            }
        }.build()
        return _PrintConnect!!
    }

@Suppress("ObjectPropertyName")
private var _PrintConnect: ImageVector? = null
