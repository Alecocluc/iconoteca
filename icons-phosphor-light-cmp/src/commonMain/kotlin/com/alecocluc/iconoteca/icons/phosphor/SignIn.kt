package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SignIn: ImageVector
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
                moveTo(140.24f, 132.24f)
                lineToRelative(-40f, 40f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(121.51f, 134f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(97.51f)
                lineTo(91.76f, 92.24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineToRelative(40f, 40f)
                arcTo(6f, 6f, 0f, false, true, 140.24f, 132.24f)
                close()
                moveTo(192f, 34f)
                horizontalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(56f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 192f, 34f)
                close()
            }
        }.build()
        return _SignIn!!
    }

@Suppress("ObjectPropertyName")
private var _SignIn: ImageVector? = null
