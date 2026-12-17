package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Diamond32: ImageVector
    get() {
        if (_Diamond32 != null) {
            return _Diamond32!!
        }
        _Diamond32 = ImageVector.Builder(
            name = "Diamond32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.82f, 2.32f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 6.36f, 0f)
                lineToRelative(10.5f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 6.36f)
                lineToRelative(-10.5f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -6.36f, 0f)
                lineToRelative(-10.5f, -10.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -6.36f)
                lineToRelative(10.5f, -10.5f)
                close()
                moveToRelative(4.95f, 1.41f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.54f, 0f)
                lineToRelative(-10.5f, 10.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 3.54f)
                lineToRelative(10.5f, 10.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.54f, 0f)
                lineToRelative(10.5f, -10.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -3.54f)
                lineToRelative(-10.5f, -10.5f)
                close()
            }
        }.build()
        return _Diamond32!!
    }

@Suppress("ObjectPropertyName")
private var _Diamond32: ImageVector? = null
