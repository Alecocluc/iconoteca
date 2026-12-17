package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Devexpress: ImageVector
    get() {
        if (_Devexpress != null) {
            return _Devexpress!!
        }
        _Devexpress = ImageVector.Builder(
            name = "Devexpress",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.4f, 0f)
                horizontalLineToRelative(21.2f)
                curveToRelative(0.8f, 0f, 1.4f, 0.6f, 1.4f, 1.4f)
                verticalLineToRelative(1.1f)
                curveToRelative(0f, 0.8f, -0.6f, 1f, -0.9f, 1f)
                curveTo(11.7f, 4.9f, 4.2f, 9.7f, 0f, 14.1f)
                verticalLineTo(1.4f)
                curveTo(0f, 0.6f, 0.6f, 0f, 1.4f, 0f)
                close()
                moveToRelative(0.022f, 19.567f)
                lineTo(1.7f, 19.2f)
                curveTo(5.3f, 14.6f, 12.4f, 8.3f, 24f, 6.3f)
                verticalLineToRelative(16.3f)
                curveToRelative(0f, 0.8f, -0.6f, 1.4f, -1.4f, 1.4f)
                horizontalLineTo(1.4f)
                curveTo(0.6f, 24f, 0f, 23.4f, 0f, 22.6f)
                verticalLineToRelative(-0.4f)
                curveToRelative(0f, -0.3f, 0.2f, -0.8f, 0.3f, -0.9f)
                curveToRelative(0.252f, -0.589f, 0.646f, -1.107f, 1.122f, -1.733f)
                close()
            }
        }.build()
        return _Devexpress!!
    }

@Suppress("ObjectPropertyName")
private var _Devexpress: ImageVector? = null
