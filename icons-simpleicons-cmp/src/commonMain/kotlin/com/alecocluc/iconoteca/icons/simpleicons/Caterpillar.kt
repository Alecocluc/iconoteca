package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Caterpillar: ImageVector
    get() {
        if (_Caterpillar != null) {
            return _Caterpillar!!
        }
        _Caterpillar = ImageVector.Builder(
            name = "Caterpillar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.901f, 11.554f)
                lineToRelative(0.802f, -4.1f)
                lineToRelative(0.798f, 4.1f)
                close()
                moveToRelative(2.869f, -6.52f)
                horizontalLineToRelative(-4.15f)
                lineTo(8.2f, 15.884f)
                lineToRelative(4.503f, -3.635f)
                lineToRelative(4.695f, 3.934f)
                close()
                moveToRelative(-2.067f, 8.156f)
                lineToRelative(-7.509f, 6.072f)
                horizontalLineTo(19.95f)
                close()
                moveTo(24f, 5.02f)
                verticalLineToRelative(2.77f)
                horizontalLineToRelative(-2.066f)
                verticalLineToRelative(11.45f)
                horizontalLineToRelative(-0.882f)
                lineToRelative(-2.436f, -2.04f)
                verticalLineTo(7.79f)
                horizontalLineToRelative(-2.057f)
                verticalLineTo(5.02f)
                close()
                moveTo(6.872f, 16.864f)
                curveToRelative(0.548f, -0.458f, 0.642f, -1.024f, 0.642f, -1.532f)
                verticalLineTo(13.2f)
                horizontalLineToRelative(-2.98f)
                verticalLineToRelative(2.894f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.748f, 0.751f)
                curveToRelative(-0.414f, 0f, -0.722f, -0.336f, -0.722f, -0.75f)
                verticalLineTo(7.893f)
                curveToRelative(0f, -0.414f, 0.308f, -0.75f, 0.722f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.749f, 0.75f)
                verticalLineToRelative(2.913f)
                horizontalLineTo(7.51f)
                verticalLineTo(7.785f)
                curveToRelative(0f, -1.67f, -1.092f, -3.044f, -3.75f, -3.047f)
                curveToRelative(-2.728f, 0f, -3.76f, 1.38f, -3.76f, 3.05f)
                verticalLineToRelative(8.563f)
                curveToRelative(0f, 1.655f, 1.314f, 2.907f, 2.995f, 2.907f)
                horizontalLineToRelative(0.922f)
                close()
            }
        }.build()
        return _Caterpillar!!
    }

@Suppress("ObjectPropertyName")
private var _Caterpillar: ImageVector? = null
