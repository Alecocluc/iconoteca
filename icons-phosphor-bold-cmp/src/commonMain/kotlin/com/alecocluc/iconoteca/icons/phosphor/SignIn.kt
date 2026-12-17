package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SignIn: ImageVector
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
                moveTo(144.49f, 136.49f)
                lineToRelative(-40f, 40f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(107f, 140f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(83f)
                lineTo(87.51f, 96.49f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineToRelative(40f, 40f)
                arcTo(12f, 12f, 0f, false, true, 144.49f, 136.49f)
                close()
                moveTo(192f, 28f)
                horizontalLineTo(136f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(52f)
                verticalLineTo(204f)
                horizontalLineTo(136f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(56f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 192f, 28f)
                close()
            }
        }.build()
        return _SignIn!!
    }

@Suppress("ObjectPropertyName")
private var _SignIn: ImageVector? = null
