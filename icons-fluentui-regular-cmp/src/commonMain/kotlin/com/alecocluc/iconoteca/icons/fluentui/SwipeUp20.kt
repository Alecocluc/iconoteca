package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SwipeUp20: ImageVector
    get() {
        if (_SwipeUp20 != null) {
            return _SwipeUp20!!
        }
        _SwipeUp20 = ImageVector.Builder(
            name = "SwipeUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.35f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineTo(9.5f, 3.71f)
                verticalLineTo(14.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(3.7f)
                lineToRelative(2.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-3f, -3f)
                close()
                moveTo(6f, 14f)
                arcToRelative(4f, 4f, 0f, false, true, 2.5f, -3.7f)
                verticalLineToRelative(1.1f)
                arcToRelative(3f, 3f, 0f, true, false, 3f, 0f)
                verticalLineToRelative(-1.1f)
                arcTo(4f, 4f, 0f, true, true, 6f, 14f)
                close()
            }
        }.build()
        return _SwipeUp20!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeUp20: ImageVector? = null
