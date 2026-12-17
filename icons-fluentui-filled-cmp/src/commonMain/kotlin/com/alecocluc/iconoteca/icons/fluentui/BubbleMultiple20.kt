package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BubbleMultiple20: ImageVector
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
                moveTo(19f, 4.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveTo(9.17f, 15.6f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 3.74f, -4.58f)
                arcToRelative(6f, 6f, 0f, false, true, -3.74f, 4.57f)
                close()
                moveTo(12f, 10f)
                arcToRelative(5f, 5f, 0f, true, true, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                close()
                moveTo(7.03f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.3f, 0.64f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.53f, 1.53f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.94f, -0.34f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.67f, 7.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, 0.3f)
                close()
            }
        }.build()
        return _BubbleMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _BubbleMultiple20: ImageVector? = null
