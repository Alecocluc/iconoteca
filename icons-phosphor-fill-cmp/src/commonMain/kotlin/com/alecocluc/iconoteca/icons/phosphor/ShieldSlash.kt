package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ShieldSlash: ImageVector
    get() {
        if (_ShieldSlash != null) {
            return _ShieldSlash!!
        }
        _ShieldSlash = ImageVector.Builder(
            name = "ShieldSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.92f, 210.61f)
                arcToRelative(8f, 8f, 0f, true, true, -11.84f, 10.77f)
                lineToRelative(-14.51f, -16f)
                arcTo(147.19f, 147.19f, 0f, false, true, 133f, 239.18f)
                arcToRelative(15.44f, 15.44f, 0f, false, true, -10f, 0f)
                curveToRelative(-15.2f, -5f, -91f, -34.76f, -91f, -124.38f)
                verticalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, 8.26f, -14f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -7.39f)
                close()
                moveTo(208f, 40f)
                horizontalLineTo(98.52f)
                arcTo(8f, 8f, 0f, false, false, 92.6f, 53.38f)
                lineTo(199.69f, 171.17f)
                arcToRelative(7.94f, 7.94f, 0f, false, false, 5.91f, 2.62f)
                arcToRelative(7.64f, 7.64f, 0f, false, false, 1.26f, -0.1f)
                arcToRelative(8f, 8f, 0f, false, false, 6f, -4.61f)
                curveToRelative(7.37f, -16.36f, 11.1f, -34.62f, 11.1f, -54.29f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 208f, 40f)
                close()
            }
        }.build()
        return _ShieldSlash!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldSlash: ImageVector? = null
