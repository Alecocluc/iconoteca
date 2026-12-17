package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkEdit20: ImageVector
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
                moveTo(18f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineToRelative(-2.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(2.16f)
                arcTo(2.5f, 2.5f, 0f, false, true, 16.5f, 8f)
                verticalLineToRelative(0.02f)
                curveToRelative(0.52f, 0.07f, 1.02f, 0.28f, 1.45f, 0.63f)
                curveToRelative(0.03f, -0.21f, 0.05f, -0.43f, 0.05f, -0.65f)
                close()
                moveTo(8.75f, 4.75f)
                arcTo(0.75f, 0.75f, 0f, false, false, 8f, 4f)
                horizontalLineTo(5.8f)
                arcToRelative(4f, 4f, 0f, false, false, 0.2f, 8f)
                horizontalLineToRelative(2.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                horizontalLineTo(5.84f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.16f, -5f)
                horizontalLineToRelative(2.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.75f)
                close()
                moveToRelative(5f, 2.5f)
                horizontalLineToRelative(-7.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(7.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                close()
                moveToRelative(-3.77f, 7.13f)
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
