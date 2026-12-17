package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Trezor: ImageVector
    get() {
        if (_Trezor != null) {
            return _Trezor!!
        }
        _Trezor = ImageVector.Builder(
            name = "Trezor",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.858f, 5.569f)
                curveToRelative(0f, -3.044f, -2.643f, -5.569f, -5.86f, -5.569f)
                curveToRelative(-3.216f, 0f, -5.856f, 2.525f, -5.856f, 5.569f)
                verticalLineToRelative(1.78f)
                horizontalLineTo(3.731f)
                verticalLineTo(20.15f)
                lineTo(11.998f, 24f)
                lineToRelative(8.271f, -3.849f)
                verticalLineTo(7.403f)
                horizontalLineToRelative(-2.411f)
                close()
                moveToRelative(-8.73f, 0f)
                curveToRelative(0f, -1.434f, 1.264f, -2.584f, 2.87f, -2.584f)
                curveToRelative(1.61f, 0f, 2.87f, 1.15f, 2.87f, 2.584f)
                verticalLineToRelative(1.78f)
                horizontalLineToRelative(-5.74f)
                close()
                moveToRelative(7.81f, 12.516f)
                lineToRelative(-4.94f, 2.298f)
                lineToRelative(-4.937f, -2.298f)
                verticalLineToRelative(-7.693f)
                horizontalLineToRelative(9.878f)
                close()
            }
        }.build()
        return _Trezor!!
    }

@Suppress("ObjectPropertyName")
private var _Trezor: ImageVector? = null
