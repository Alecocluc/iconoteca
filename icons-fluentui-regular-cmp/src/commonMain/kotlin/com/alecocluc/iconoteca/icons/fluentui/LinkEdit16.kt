package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LinkEdit16: ImageVector
    get() {
        if (_LinkEdit16 != null) {
            return _LinkEdit16!!
        }
        _LinkEdit16 = ImageVector.Builder(
            name = "LinkEdit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 3f)
                horizontalLineTo(9.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, 1f)
                horizontalLineToRelative(1.16f)
                curveToRelative(0.81f, 0.06f, 1.52f, 0.5f, 1.94f, 1.14f)
                curveToRelative(0.34f, -0.12f, 0.7f, -0.16f, 1.06f, -0.13f)
                arcTo(3.5f, 3.5f, 0f, false, false, 10.5f, 3f)
                close()
                moveToRelative(0.49f, 3.39f)
                lineToRelative(-0.61f, 0.61f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineToRelative(5.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.49f, 0.39f)
                close()
                moveToRelative(2.15f, -0.36f)
                curveToRelative(-0.06f, 0f, -0.12f, 0.02f, -0.18f, 0.04f)
                curveToRelative(-0.23f, 0.08f, -0.44f, 0.2f, -0.62f, 0.38f)
                lineTo(9.06f, 9.73f)
                lineToRelative(-1.01f, 1.01f)
                curveToRelative(-0.36f, 0.36f, -0.61f, 0.8f, -0.73f, 1.3f)
                lineToRelative(-0.3f, 1.2f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.73f, 0.74f)
                lineToRelative(1.22f, -0.3f)
                curveToRelative(0.48f, -0.12f, 0.93f, -0.38f, 1.29f, -0.73f)
                lineToRelative(4.28f, -4.29f)
                arcToRelative(1.56f, 1.56f, 0f, false, false, -1.4f, -2.63f)
                close()
                moveTo(6.5f, 3f)
                horizontalLineTo(5.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0.2f, 7f)
                horizontalLineToRelative(1f)
                lineToRelative(0.09f, -0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.1f, -1f)
                horizontalLineTo(5.35f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 4f)
                horizontalLineToRelative(1.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.1f, -1f)
                close()
            }
        }.build()
        return _LinkEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _LinkEdit16: ImageVector? = null
