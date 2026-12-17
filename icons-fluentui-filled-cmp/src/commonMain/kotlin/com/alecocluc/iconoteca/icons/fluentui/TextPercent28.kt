package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextPercent28: ImageVector
    get() {
        if (_TextPercent28 != null) {
            return _TextPercent28!!
        }
        _TextPercent28 = ImageVector.Builder(
            name = "TextPercent28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.3f, 3.17f)
                arcToRelative(1f, 1f, 0f, false, true, 0.28f, 1.39f)
                lineToRelative(-13.5f, 20f)
                arcToRelative(1f, 1f, 0f, true, true, -1.65f, -1.12f)
                lineToRelative(13.49f, -20f)
                arcToRelative(1f, 1f, 0f, false, true, 1.39f, -0.27f)
                close()
                moveTo(7.5f, 5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(-5f, 3f)
                arcToRelative(5f, 5f, 0f, true, true, 10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, -10f, 0f)
                close()
                moveToRelative(15f, 12f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(3f, -5f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                close()
            }
        }.build()
        return _TextPercent28!!
    }

@Suppress("ObjectPropertyName")
private var _TextPercent28: ImageVector? = null
