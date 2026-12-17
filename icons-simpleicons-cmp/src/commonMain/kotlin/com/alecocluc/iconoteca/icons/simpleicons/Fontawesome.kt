package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Fontawesome: ImageVector
    get() {
        if (_Fontawesome != null) {
            return _Fontawesome!!
        }
        _Fontawesome = ImageVector.Builder(
            name = "Fontawesome",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.3934f, 4.5f)
                curveToRelative(0.6837f, -0.4317f, 1.1379f, -1.194f, 1.1379f, -2.0625f)
                curveTo(5.5313f, 1.0913f, 4.4398f, 0f, 3.0938f, 0f)
                curveTo(1.7475f, 0f, 0.6563f, 1.0913f, 0.6563f, 2.4375f)
                curveToRelative(0f, 0.7805f, 0.3668f, 1.4753f, 0.9375f, 1.9214f)
                verticalLineTo(24f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(17.5126f)
                curveToRelative(0.6834f, 0f, 1.2373f, -0.554f, 1.2373f, -1.2373f)
                arcToRelative(1.237f, 1.237f, 0f, false, false, -0.1066f, -0.5027f)
                lineToRelative(-2.8934f, -6.51f)
                lineToRelative(2.8934f, -6.51f)
                arcToRelative(1.237f, 1.237f, 0f, false, false, 0.1066f, -0.5026f)
                curveToRelative(0f, -0.6834f, -0.5539f, -1.2374f, -1.2373f, -1.2374f)
                close()
            }
        }.build()
        return _Fontawesome!!
    }

@Suppress("ObjectPropertyName")
private var _Fontawesome: ImageVector? = null
