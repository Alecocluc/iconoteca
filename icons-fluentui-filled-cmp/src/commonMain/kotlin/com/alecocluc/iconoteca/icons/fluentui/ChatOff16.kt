package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatOff16: ImageVector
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
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, false, true, 5.9f, 10.77f)
                lineTo(9.11f, 7f)
                horizontalLineToRelative(1.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(8.12f)
                lineToRelative(-3.9f, -3.9f)
                arcTo(6.97f, 6.97f, 0f, false, true, 8f, 1f)
                close()
                moveTo(5.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.47f, -0.33f)
                lineTo(8.29f, 9f)
                horizontalLineTo(5.5f)
                close()
                moveToRelative(-0.17f, -2.97f)
                arcTo(0.5f, 0.5f, 0f, false, false, 5.5f, 7f)
                horizontalLineToRelative(0.8f)
                lineToRelative(-0.97f, -0.97f)
                close()
            }
        }.build()
        return _ChatOff16!!
    }

@Suppress("ObjectPropertyName")
private var _ChatOff16: ImageVector? = null
