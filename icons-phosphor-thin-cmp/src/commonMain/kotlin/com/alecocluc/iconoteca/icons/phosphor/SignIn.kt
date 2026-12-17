package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SignIn: ImageVector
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
                moveTo(138.83f, 130.83f)
                lineToRelative(-40f, 40f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(126.34f, 132f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(126.34f)
                lineTo(93.17f, 90.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineToRelative(40f, 40f)
                arcTo(4f, 4f, 0f, false, true, 138.83f, 130.83f)
                close()
                moveTo(192f, 36f)
                horizontalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 192f, 36f)
                close()
            }
        }.build()
        return _SignIn!!
    }

@Suppress("ObjectPropertyName")
private var _SignIn: ImageVector? = null
