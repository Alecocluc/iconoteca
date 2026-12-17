package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardChatEmpty24: ImageVector
    get() {
        if (_ClipboardChatEmpty24 != null) {
            return _ClipboardChatEmpty24!!
        }
        _ClipboardChatEmpty24 = ImageVector.Builder(
            name = "ClipboardChatEmpty24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.75f, 2f)
                curveToRelative(1.16f, 0f, 2.11f, 0.88f, 2.24f, 2f)
                horizontalLineToRelative(1.76f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineTo(9.5f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -11.3f, 9.16f)
                lineToRelative(-0.63f, 2.09f)
                curveToRelative(-0.12f, 0.42f, -0.08f, 0.87f, 0.1f, 1.25f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(6.25f)
                curveTo(4f, 5.01f, 5f, 4f, 6.25f, 4f)
                horizontalLineToRelative(1.76f)
                curveToRelative(0.13f, -1.12f, 1.08f, -2f, 2.24f, -2f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(-3.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                close()
                moveTo(22f, 15.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -9.57f, 5.73f)
                lineToRelative(-2.46f, 0.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.94f, -0.93f)
                lineToRelative(0.74f, -2.47f)
                arcTo(6.5f, 6.5f, 0f, true, true, 22f, 15.5f)
                close()
            }
        }.build()
        return _ClipboardChatEmpty24!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardChatEmpty24: ImageVector? = null
