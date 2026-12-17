package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatAdd16: ImageVector
    get() {
        if (_ChatAdd16 != null) {
            return _ChatAdd16!!
        }
        _ChatAdd16 = ImageVector.Builder(
            name = "ChatAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, true, -3.54f, 13.04f)
                lineToRelative(-2.8f, 0.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.63f)
                lineToRelative(0.93f, -2.8f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(6f, 6f, 0f, false, false, -5.07f, 9.2f)
                curveToRelative(0.08f, 0.13f, 0.1f, 0.29f, 0.05f, 0.43f)
                lineToRelative(-0.69f, 2.08f)
                lineToRelative(2.08f, -0.7f)
                curveToRelative(0.15f, -0.03f, 0.29f, -0.03f, 0.42f, 0.06f)
                arcTo(6f, 6f, 0f, true, false, 8f, 2f)
                close()
                moveToRelative(0f, 2.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(8.5f)
                verticalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(8.5f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _ChatAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _ChatAdd16: ImageVector? = null
