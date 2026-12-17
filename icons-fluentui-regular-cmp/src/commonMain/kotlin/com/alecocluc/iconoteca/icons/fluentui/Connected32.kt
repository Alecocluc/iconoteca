package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Connected32: ImageVector
    get() {
        if (_Connected32 != null) {
            return _Connected32!!
        }
        _Connected32 = ImageVector.Builder(
            name = "Connected32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveTo(2f, 6.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 8.31f, 2.4f)
                lineToRelative(3.3f, 3.29f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, 4.79f, 0f)
                lineToRelative(3.29f, -3.3f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 1.41f, 1.41f)
                lineToRelative(-3.29f, 3.3f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, 0f, 4.8f)
                lineToRelative(3.3f, 3.29f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -1.41f, 1.41f)
                lineToRelative(-3.3f, -3.29f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, -4.8f, 0f)
                lineToRelative(-3.29f, 3.3f)
                arcTo(4.5f, 4.5f, 0f, true, true, 8.9f, 21.7f)
                lineToRelative(3.29f, -3.3f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, 0f, -4.8f)
                lineToRelative(-3.3f, -3.29f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 6.5f)
                close()
                moveTo(25.5f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveTo(4f, 25.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                close()
                moveToRelative(12f, -12f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(7f, 12f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                close()
            }
        }.build()
        return _Connected32!!
    }

@Suppress("ObjectPropertyName")
private var _Connected32: ImageVector? = null
