package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SwipeRight24: ImageVector
    get() {
        if (_SwipeRight24 != null) {
            return _SwipeRight24!!
        }
        _SwipeRight24 = ImageVector.Builder(
            name = "SwipeRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 12f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(11.59f)
                lineToRelative(-1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.08f, 1.31f)
                lineToRelative(0.08f, 0.1f)
                arcToRelative(1f, 1f, 0f, false, false, 1.32f, 0.08f)
                lineToRelative(0.1f, -0.08f)
                lineToRelative(3f, -3f)
                arcToRelative(1f, 1f, 0f, false, false, 0.08f, -1.32f)
                lineToRelative(-0.08f, -0.1f)
                lineToRelative(-3f, -3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.5f, 1.32f)
                lineToRelative(0.08f, 0.1f)
                lineTo(18.6f, 11f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
                moveToRelative(-4f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, 9.58f, 2f)
                horizontalLineToRelative(-1.7f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -4f)
                horizontalLineToRelative(1.7f)
                arcTo(5f, 5f, 0f, false, false, 2f, 12f)
                close()
            }
        }.build()
        return _SwipeRight24!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeRight24: ImageVector? = null
