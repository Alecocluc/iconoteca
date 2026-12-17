package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextPercent20: ImageVector
    get() {
        if (_TextPercent20 != null) {
            return _TextPercent20!!
        }
        _TextPercent20 = ImageVector.Builder(
            name = "TextPercent20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.66f, 3.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.14f, 0.69f)
                lineToRelative(-8.77f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.83f, -0.56f)
                lineToRelative(8.77f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.13f)
                close()
                moveTo(6f, 4f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(9f, 8f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(2f, -3f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
        }.build()
        return _TextPercent20!!
    }

@Suppress("ObjectPropertyName")
private var _TextPercent20: ImageVector? = null
