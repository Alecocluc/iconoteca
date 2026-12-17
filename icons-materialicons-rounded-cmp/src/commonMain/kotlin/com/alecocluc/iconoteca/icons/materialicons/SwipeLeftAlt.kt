package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SwipeLeftAlt: ImageVector
    get() {
        if (_SwipeLeftAlt != null) {
            return _SwipeLeftAlt!!
        }
        _SwipeLeftAlt = ImageVector.Builder(
            name = "SwipeLeftAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.1f, 13f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, -2f)
                horizontalLineTo(5.83f)
                lineToRelative(0.88f, -0.88f)
                arcTo(0.996f, 0.996f, 0f, true, false, 5.3f, 8.71f)
                lineTo(2.71f, 11.3f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineTo(5.3f, 15.3f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(5.83f, 13f)
                horizontalLineToRelative(4.27f)
                close()
            }
        }.build()
        return _SwipeLeftAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeLeftAlt: ImageVector? = null
