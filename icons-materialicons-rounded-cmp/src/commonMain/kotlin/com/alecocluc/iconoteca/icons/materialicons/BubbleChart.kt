package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.BubbleChart: ImageVector
    get() {
        if (_BubbleChart != null) {
            return _BubbleChart!!
        }
        _BubbleChart = ImageVector.Builder(
            name = "BubbleChart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 14.4f)
                arcToRelative(3.2f, 3.2f, 0f, true, false, 6.4f, 0f)
                arcToRelative(3.2f, 3.2f, 0f, true, false, -6.4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.8f, 18f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.4f, 8.8f)
                arcToRelative(4.8f, 4.8f, 0f, true, false, 9.6f, 0f)
                arcToRelative(4.8f, 4.8f, 0f, true, false, -9.6f, 0f)
                close()
            }
        }.build()
        return _BubbleChart!!
    }

@Suppress("ObjectPropertyName")
private var _BubbleChart: ImageVector? = null
