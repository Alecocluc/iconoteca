package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LinkEdit20: ImageVector
    get() {
        if (_LinkEdit20 != null) {
            return _LinkEdit20!!
        }
        _LinkEdit20 = ImageVector.Builder(
            name = "LinkEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 4.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 4f)
                horizontalLineTo(5.78f)
                arcTo(4f, 4f, 0f, false, false, 6f, 12f)
                horizontalLineToRelative(2.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.1f, -1f)
                horizontalLineTo(5.8f)
                arcTo(3f, 3f, 0f, false, true, 6f, 5f)
                horizontalLineToRelative(2.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.5f)
                close()
                moveTo(18f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineToRelative(-2.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, 1f)
                horizontalLineToRelative(2.2f)
                arcTo(3f, 3f, 0f, false, true, 17f, 8.14f)
                curveToRelative(0.33f, 0.1f, 0.66f, 0.28f, 0.95f, 0.52f)
                curveToRelative(0.03f, -0.21f, 0.05f, -0.43f, 0.05f, -0.65f)
                close()
                moveToRelative(-4f, -0.5f)
                horizontalLineTo(5.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.09f, 1f)
                horizontalLineToRelative(8.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.1f, -1f)
                close()
                moveToRelative(-4.02f, 6.88f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, false, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.08f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.38f, 0.3f, -0.73f, 0.58f, -1.01f)
                close()
            }
        }.build()
        return _LinkEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _LinkEdit20: ImageVector? = null
