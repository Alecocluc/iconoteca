package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BubbleMultiple20: ImageVector
    get() {
        if (_BubbleMultiple20 != null) {
            return _BubbleMultiple20!!
        }
        _BubbleMultiple20 = ImageVector.Builder(
            name = "BubbleMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 2f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveTo(12f, 4.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveTo(3f, 10f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(4f, -5f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcTo(5f, 5f, 0f, false, false, 7f, 5f)
                close()
                moveToRelative(5.5f, 13f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.33f, -2.4f)
                curveToRelative(0.32f, -0.13f, 0.63f, -0.28f, 0.91f, -0.45f)
                arcTo(2.5f, 2.5f, 0f, true, false, 12.66f, 12f)
                curveToRelative(0.1f, -0.31f, 0.2f, -0.64f, 0.25f, -0.98f)
                arcTo(3.5f, 3.5f, 0f, false, true, 12.5f, 18f)
                close()
                moveTo(7.67f, 7.2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.34f, 0.94f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.53f, 1.53f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.94f, -0.34f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.67f, 7.2f)
                close()
            }
        }.build()
        return _BubbleMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _BubbleMultiple20: ImageVector? = null
