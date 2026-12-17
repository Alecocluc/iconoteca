package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SwipeDown24: ImageVector
    get() {
        if (_SwipeDown24 != null) {
            return _SwipeDown24!!
        }
        _SwipeDown24 = ImageVector.Builder(
            name = "SwipeDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(11.59f)
                lineToRelative(1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.31f, -0.08f)
                lineToRelative(0.1f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, true, 0.08f, 1.32f)
                lineToRelative(-0.08f, 0.1f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, 0.08f)
                lineToRelative(-0.1f, -0.08f)
                lineToRelative(-3f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, -1.5f)
                lineToRelative(0.1f, 0.08f)
                lineTo(11f, 18.6f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(0f, -4f)
                arcToRelative(5f, 5f, 0f, false, true, 2f, 9.58f)
                verticalLineToRelative(-1.7f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(1.7f)
                arcTo(5f, 5f, 0f, false, true, 12f, 2f)
                close()
            }
        }.build()
        return _SwipeDown24!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeDown24: ImageVector? = null
