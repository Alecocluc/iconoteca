package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatCheckmark32: ImageVector
    get() {
        if (_ChatCheckmark32 != null) {
            return _ChatCheckmark32!!
        }
        _ChatCheckmark32 = ImageVector.Builder(
            name = "ChatCheckmark32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, true, true, -6.56f, 26.37f)
                lineToRelative(-5.53f, 1.57f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.85f, -1.85f)
                lineToRelative(1.57f, -5.53f)
                arcTo(14f, 14f, 0f, false, true, 16f, 2f)
                close()
                moveToRelative(6.7f, 9.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-6.8f, 6.79f)
                lineToRelative(-3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(7.5f, -7.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                close()
            }
        }.build()
        return _ChatCheckmark32!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCheckmark32: ImageVector? = null
