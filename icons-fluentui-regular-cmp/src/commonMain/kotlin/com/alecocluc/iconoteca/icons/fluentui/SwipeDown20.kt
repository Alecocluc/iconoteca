package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SwipeDown20: ImageVector
    get() {
        if (_SwipeDown20 != null) {
            return _SwipeDown20!!
        }
        _SwipeDown20 = ImageVector.Builder(
            name = "SwipeDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 6f)
                arcToRelative(4f, 4f, 0f, false, true, -2.5f, 3.7f)
                verticalLineTo(8.6f)
                arcToRelative(3f, 3f, 0f, true, false, -3f, 0f)
                verticalLineToRelative(1.1f)
                arcTo(4f, 4f, 0f, true, true, 14f, 6f)
                close()
                moveTo(9.65f, 17.85f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2.15f, 2.14f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(10.8f)
                lineToRelative(-2.15f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(3f, 3f)
                close()
            }
        }.build()
        return _SwipeDown20!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeDown20: ImageVector? = null
