package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SmileyWink: ImageVector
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
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveTo(76f, 108f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 76f, 108f)
                close()
                moveToRelative(112f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(24f)
                arcTo(12f, 12f, 0f, false, true, 188f, 108f)
                close()
                moveToRelative(-9.61f, 50f)
                curveToRelative(-11f, 19.06f, -29.39f, 30f, -50.39f, 30f)
                reflectiveCurveToRelative(-39.36f, -10.93f, -50.39f, -30f)
                arcToRelative(12f, 12f, 0f, false, true, 20.78f, -12f)
                curveToRelative(3.89f, 6.73f, 12.91f, 18f, 29.61f, 18f)
                reflectiveCurveToRelative(25.72f, -11.28f, 29.61f, -18f)
                arcToRelative(12f, 12f, 0f, true, true, 20.78f, 12f)
                close()
            }
        }.build()
        return _SmileyWink!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyWink: ImageVector? = null
