package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardChatEmpty48: ImageVector
    get() {
        if (_ClipboardChatEmpty48 != null) {
            return _ClipboardChatEmpty48!!
        }
        _ClipboardChatEmpty48 = ImageVector.Builder(
            name = "ClipboardChatEmpty48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27.75f, 4f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 4.06f, 3f)
                horizontalLineToRelative(3.94f)
                curveTo(38.1f, 7f, 40f, 8.9f, 40f, 11.25f)
                verticalLineToRelative(7.76f)
                arcToRelative(15f, 15f, 0f, false, false, -24f, 12f)
                verticalLineToRelative(0.52f)
                curveToRelative(0.08f, 2.1f, 0.6f, 4.1f, 1.45f, 5.9f)
                lineToRelative(-1.31f, 4.39f)
                curveToRelative(-0.22f, 0.73f, -0.17f, 1.5f, 0.11f, 2.18f)
                horizontalLineToRelative(-4f)
                arcTo(4.25f, 4.25f, 0f, false, true, 8f, 39.75f)
                verticalLineToRelative(-28.5f)
                curveTo(8f, 8.9f, 9.9f, 7f, 12.25f, 7f)
                horizontalLineToRelative(3.94f)
                curveToRelative(0.53f, -1.74f, 2.15f, -3f, 4.06f, -3f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(-7.5f, 2.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, 3.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(44f, 31f)
                arcToRelative(13f, 13f, 0f, false, true, -19.24f, 11.4f)
                lineToRelative(-5.15f, 1.55f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.56f, -1.56f)
                lineToRelative(1.55f, -5.15f)
                arcToRelative(12.93f, 12.93f, 0f, false, true, -1.6f, -5.78f)
                verticalLineTo(31f)
                arcToRelative(13f, 13f, 0f, false, true, 26f, 0f)
                close()
            }
        }.build()
        return _ClipboardChatEmpty48!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardChatEmpty48: ImageVector? = null
