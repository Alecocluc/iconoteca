package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Diamond16: ImageVector
    get() {
        if (_Diamond16 != null) {
            return _Diamond16!!
        }
        _Diamond16 = ImageVector.Builder(
            name = "Diamond16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.23f, 1.23f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.54f, 0f)
                lineToRelative(5f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 3.54f)
                lineToRelative(-5f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.54f, 0f)
                lineToRelative(-5f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -3.54f)
                lineToRelative(5f, -5f)
                close()
                moveToRelative(2.83f, 0.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                lineToRelative(-5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.13f)
                lineToRelative(5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 0f)
                lineToRelative(5f, -5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineToRelative(-5f, -5f)
                close()
            }
        }.build()
        return _Diamond16!!
    }

@Suppress("ObjectPropertyName")
private var _Diamond16: ImageVector? = null
