package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextPercent32: ImageVector
    get() {
        if (_TextPercent32 != null) {
            return _TextPercent32!!
        }
        _TextPercent32 = ImageVector.Builder(
            name = "TextPercent32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.65f, 3.17f)
                arcToRelative(1f, 1f, 0f, false, true, 0.27f, 1.39f)
                lineToRelative(-16.19f, 24f)
                arcToRelative(1f, 1f, 0f, true, true, -1.65f, -1.12f)
                lineToRelative(16.18f, -24f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -0.27f)
                close()
                moveTo(9f, 5f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(3f, 9f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 3f, 9f)
                close()
                moveToRelative(16f, 14f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(4f, -6f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _TextPercent32!!
    }

@Suppress("ObjectPropertyName")
private var _TextPercent32: ImageVector? = null
