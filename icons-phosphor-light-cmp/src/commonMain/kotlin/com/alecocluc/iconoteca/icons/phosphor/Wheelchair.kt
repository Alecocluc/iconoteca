package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Wheelchair: ImageVector
    get() {
        if (_Wheelchair != null) {
            return _Wheelchair!!
        }
        _Wheelchair = ImageVector.Builder(
            name = "Wheelchair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(253.69f, 190.1f)
                arcToRelative(6f, 6f, 0f, false, false, -7.59f, -3.79f)
                lineTo(227f, 192.66f)
                lineToRelative(-29.68f, -59.34f)
                arcTo(6f, 6f, 0f, false, false, 192f, 130f)
                horizontalLineTo(110f)
                verticalLineTo(102.05f)
                curveToRelative(0.66f, 0f, 1.33f, 0f, 2f, 0f)
                horizontalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(112f)
                curveToRelative(-0.67f, 0f, -1.33f, 0f, -2f, 0f)
                verticalLineTo(77.4f)
                arcToRelative(30f, 30f, 0f, true, false, -12f, 0f)
                verticalLineToRelative(14f)
                arcTo(70f, 70f, 0f, false, false, 112f, 230f)
                curveToRelative(32.62f, 0f, 62f, -22.08f, 69.81f, -52.5f)
                arcToRelative(6f, 6f, 0f, false, false, -11.62f, -3f)
                curveToRelative(-6.49f, 25.21f, -31f, 43.5f, -58.19f, 43.5f)
                arcTo(58f, 58f, 0f, false, true, 98f, 103.72f)
                verticalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(84.29f)
                lineToRelative(30.34f, 60.68f)
                arcToRelative(6f, 6f, 0f, false, false, 7.27f, 3f)
                lineToRelative(24f, -8f)
                arcTo(6f, 6f, 0f, false, false, 253.69f, 190.1f)
                close()
                moveTo(86f, 48f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 86f, 48f)
                close()
            }
        }.build()
        return _Wheelchair!!
    }

@Suppress("ObjectPropertyName")
private var _Wheelchair: ImageVector? = null
