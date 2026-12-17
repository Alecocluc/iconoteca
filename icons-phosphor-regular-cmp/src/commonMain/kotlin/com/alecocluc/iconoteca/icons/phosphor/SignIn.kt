package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.SignIn: ImageVector
    get() {
        if (_SignIn != null) {
            return _SignIn!!
        }
        _SignIn = ImageVector.Builder(
            name = "SignIn",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(141.66f, 133.66f)
                lineToRelative(-40f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(116.69f, 136f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(92.69f)
                lineTo(90.34f, 93.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineToRelative(40f, 40f)
                arcTo(8f, 8f, 0f, false, true, 141.66f, 133.66f)
                close()
                moveTo(192f, 32f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(56f)
                verticalLineTo(208f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(56f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 192f, 32f)
                close()
            }
        }.build()
        return _SignIn!!
    }

@Suppress("ObjectPropertyName")
private var _SignIn: ImageVector? = null
