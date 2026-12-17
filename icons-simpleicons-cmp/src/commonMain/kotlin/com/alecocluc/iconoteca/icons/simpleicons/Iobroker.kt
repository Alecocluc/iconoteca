package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Iobroker: ImageVector
    get() {
        if (_Iobroker != null) {
            return _Iobroker!!
        }
        _Iobroker = ImageVector.Builder(
            name = "Iobroker",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveToRelative(-0.61f, 0f, -1.201f, 0.044f, -1.787f, 0.133f)
                verticalLineToRelative(3.285f)
                arcToRelative(8.943f, 8.943f, 0f, false, true, 3.574f, 0.004f)
                verticalLineTo(0.139f)
                arcTo(11.83f, 11.83f, 0f, false, false, 12f, 0f)
                close()
                moveTo(9.38f, 0.295f)
                curveTo(4.084f, 1.5f, 0.13f, 6.283f, 0.13f, 12f)
                curveTo(0.129f, 18.628f, 5.44f, 24f, 12f, 24f)
                reflectiveCurveToRelative(11.871f, -5.372f, 11.871f, -12f)
                curveToRelative(0f, -5.717f, -3.953f, -10.499f, -9.246f, -11.705f)
                verticalLineToRelative(3.34f)
                curveToRelative(3.575f, 1.113f, 6.18f, 4.44f, 6.18f, 8.365f)
                curveToRelative(0f, 4.83f, -3.949f, 8.76f, -8.8f, 8.76f)
                curveToRelative(-4.85f, 0f, -8.804f, -3.93f, -8.804f, -8.76f)
                curveToRelative(0f, -3.924f, 2.605f, -7.247f, 6.18f, -8.365f)
                verticalLineTo(0.295f)
                close()
                moveTo(12f, 4.137f)
                curveToRelative(-0.616f, 0f, -1.212f, 0.068f, -1.783f, 0.2f)
                verticalLineTo(19.53f)
                arcTo(7.887f, 7.887f, 0f, false, false, 12f, 19.73f)
                curveToRelative(0.616f, 0f, 1.211f, -0.068f, 1.787f, -0.2f)
                verticalLineTo(4.343f)
                arcTo(7.65f, 7.65f, 0f, false, false, 12f, 4.137f)
                close()
            }
        }.build()
        return _Iobroker!!
    }

@Suppress("ObjectPropertyName")
private var _Iobroker: ImageVector? = null
