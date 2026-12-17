package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Straight: ImageVector
    get() {
        if (_Straight != null) {
            return _Straight!!
        }
        _Straight = ImageVector.Builder(
            name = "Straight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 234f)
                lineTo(381f, 303f)
                quadTo(372f, 312f, 360f, 312f)
                quadTo(348f, 312f, 339f, 303f)
                quadTo(330f, 294f, 330f, 282f)
                quadTo(330f, 270f, 339f, 261f)
                lineTo(459f, 141f)
                quadTo(468f, 132f, 480f, 132f)
                quadTo(492f, 132f, 501f, 141f)
                lineTo(621f, 261f)
                quadTo(630f, 270f, 630f, 282f)
                quadTo(630f, 294f, 621f, 303f)
                quadTo(612f, 312f, 600f, 312f)
                quadTo(588f, 312f, 579f, 303f)
                lineTo(510f, 234f)
                lineTo(510f, 810f)
                quadTo(510f, 823f, 501.5f, 831.5f)
                quadTo(493f, 840f, 480f, 840f)
                quadTo(467f, 840f, 458.5f, 831.5f)
                quadTo(450f, 823f, 450f, 810f)
                lineTo(450f, 234f)
                close()
            }
        }.build()
        return _Straight!!
    }

@Suppress("ObjectPropertyName")
private var _Straight: ImageVector? = null
