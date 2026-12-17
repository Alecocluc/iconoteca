package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SwipeRight20: ImageVector
    get() {
        if (_SwipeRight20 != null) {
            return _SwipeRight20!!
        }
        _SwipeRight20 = ImageVector.Builder(
            name = "SwipeRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6f)
                arcToRelative(4f, 4f, 0f, false, true, 3.7f, 2.5f)
                horizontalLineTo(8.6f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 3f)
                horizontalLineToRelative(1.1f)
                arcTo(4f, 4f, 0f, true, true, 6f, 6f)
                close()
                moveToRelative(8.85f, 7.35f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2.14f, 2.15f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(10.8f)
                lineToRelative(-2.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                close()
            }
        }.build()
        return _SwipeRight20!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeRight20: ImageVector? = null
