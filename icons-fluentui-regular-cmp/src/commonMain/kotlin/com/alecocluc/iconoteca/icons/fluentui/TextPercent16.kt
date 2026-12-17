package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextPercent16: ImageVector
    get() {
        if (_TextPercent16 != null) {
            return _TextPercent16!!
        }
        _TextPercent16 = ImageVector.Builder(
            name = "TextPercent16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.99f, 2.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.13f, 0.69f)
                lineToRelative(-7.41f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.83f, -0.56f)
                lineToRelative(7.41f, -11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.13f)
                close()
                moveTo(4.5f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(2f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveToRelative(8f, 7f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(11.5f, 9f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
            }
        }.build()
        return _TextPercent16!!
    }

@Suppress("ObjectPropertyName")
private var _TextPercent16: ImageVector? = null
