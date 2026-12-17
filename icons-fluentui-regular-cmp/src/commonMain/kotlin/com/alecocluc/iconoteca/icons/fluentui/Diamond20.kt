package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Diamond20: ImageVector
    get() {
        if (_Diamond20 != null) {
            return _Diamond20!!
        }
        _Diamond20 = ImageVector.Builder(
            name = "Diamond20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.88f, 1.88f)
                arcToRelative(3f, 3f, 0f, false, true, 4.24f, 0f)
                lineToRelative(6f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 4.24f)
                lineToRelative(-6f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, -4.24f, 0f)
                lineToRelative(-6f, -6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -4.24f)
                lineToRelative(6f, -6f)
                close()
                moveToRelative(3.53f, 0.7f)
                arcToRelative(2f, 2f, 0f, false, false, -2.83f, 0f)
                lineToRelative(-6f, 6f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.83f)
                lineToRelative(6f, 6f)
                arcToRelative(2f, 2f, 0f, false, false, 2.83f, 0f)
                lineToRelative(6f, -6f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -2.83f)
                lineToRelative(-6f, -6f)
                close()
            }
        }.build()
        return _Diamond20!!
    }

@Suppress("ObjectPropertyName")
private var _Diamond20: ImageVector? = null
