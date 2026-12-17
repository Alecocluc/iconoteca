package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SmileyWink: ImageVector
    get() {
        if (_SmileyWink != null) {
            return _SmileyWink!!
        }
        _SmileyWink = ImageVector.Builder(
            name = "SmileyWink",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveTo(82f, 108f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 82f, 108f)
                close()
                moveToRelative(100f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(24f)
                arcTo(6f, 6f, 0f, false, true, 182f, 108f)
                close()
                moveToRelative(-8.81f, 47f)
                curveToRelative(-9.92f, 17.16f, -26.39f, 27f, -45.19f, 27f)
                reflectiveCurveToRelative(-35.27f, -9.84f, -45.19f, -27f)
                arcToRelative(6f, 6f, 0f, false, true, 10.38f, -6f)
                curveToRelative(7.84f, 13.54f, 20.2f, 21f, 34.81f, 21f)
                reflectiveCurveToRelative(27f, -7.46f, 34.81f, -21f)
                arcToRelative(6f, 6f, 0f, true, true, 10.38f, 6f)
                close()
            }
        }.build()
        return _SmileyWink!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyWink: ImageVector? = null
