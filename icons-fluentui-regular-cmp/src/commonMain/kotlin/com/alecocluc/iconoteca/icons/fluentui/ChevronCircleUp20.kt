package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronCircleUp20: ImageVector
    get() {
        if (_ChevronCircleUp20 != null) {
            return _ChevronCircleUp20!!
        }
        _ChevronCircleUp20 = ImageVector.Builder(
            name = "ChevronCircleUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 10f)
                arcToRelative(7f, 7f, 0f, true, false, 14f, 0f)
                arcToRelative(7f, 7f, 0f, false, false, -14f, 0f)
                close()
                moveToRelative(7f, 8f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(-3.15f, -6.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(3.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(10f, 8.71f)
                lineToRelative(-3.15f, 3.14f)
                close()
            }
        }.build()
        return _ChevronCircleUp20!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleUp20: ImageVector? = null
