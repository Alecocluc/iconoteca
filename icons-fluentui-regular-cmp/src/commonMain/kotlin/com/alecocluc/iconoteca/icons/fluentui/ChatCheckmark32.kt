package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatCheckmark32: ImageVector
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
                moveToRelative(0f, 2f)
                arcTo(12f, 12f, 0f, false, false, 5.57f, 21.94f)
                arcToRelative(1f, 1f, 0f, false, true, 0.1f, 0.77f)
                lineToRelative(-1.44f, 5.06f)
                lineToRelative(5.06f, -1.43f)
                arcToRelative(1f, 1f, 0f, false, true, 0.77f, 0.09f)
                arcTo(12f, 12f, 0f, true, false, 16f, 4f)
                close()
                moveToRelative(5.3f, 7.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.4f)
                lineToRelative(-7.5f, 7.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-4f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.4f)
                lineToRelative(3.3f, 3.29f)
                lineToRelative(6.8f, -6.8f)
                close()
            }
        }.build()
        return _ChatCheckmark32!!
    }

@Suppress("ObjectPropertyName")
private var _ChatCheckmark32: ImageVector? = null
