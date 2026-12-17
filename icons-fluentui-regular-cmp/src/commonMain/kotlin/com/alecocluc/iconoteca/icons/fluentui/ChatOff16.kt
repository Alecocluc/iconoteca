package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatOff16: ImageVector
    get() {
        if (_ChatOff16 != null) {
            return _ChatOff16!!
        }
        _ChatOff16 = ImageVector.Builder(
            name = "ChatOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-1.57f, -1.56f)
                arcToRelative(6.97f, 6.97f, 0f, false, true, -8.12f, 0.75f)
                lineToRelative(-2.8f, 0.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.63f)
                lineToRelative(0.93f, -2.8f)
                arcToRelative(6.97f, 6.97f, 0f, false, true, 0.75f, -8.12f)
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(2.27f, 2.98f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, -0.49f, 7.08f)
                curveToRelative(0.08f, 0.12f, 0.1f, 0.28f, 0.05f, 0.42f)
                lineToRelative(-0.69f, 2.08f)
                lineToRelative(2.08f, -0.7f)
                curveToRelative(0.15f, -0.03f, 0.29f, -0.03f, 0.42f, 0.06f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, 7.08f, -0.49f)
                lineToRelative(-2.9f, -2.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, 0.32f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-2f, -2f)
                horizontalLineToRelative(-0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.17f, -0.97f)
                lineToRelative(-1.91f, -1.9f)
                close()
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, false, true, 5.9f, 10.77f)
                lineToRelative(-0.73f, -0.72f)
                arcToRelative(6f, 6f, 0f, false, false, -8.21f, -8.21f)
                lineToRelative(-0.73f, -0.74f)
                arcTo(6.97f, 6.97f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(2.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(9.12f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(2.38f)
                close()
            }
        }.build()
        return _ChatOff16!!
    }

@Suppress("ObjectPropertyName")
private var _ChatOff16: ImageVector? = null
