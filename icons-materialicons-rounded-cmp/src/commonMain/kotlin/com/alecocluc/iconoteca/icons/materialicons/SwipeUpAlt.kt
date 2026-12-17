package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SwipeUpAlt: ImageVector
    get() {
        if (_SwipeUpAlt != null) {
            return _SwipeUpAlt!!
        }
        _SwipeUpAlt = ImageVector.Builder(
            name = "SwipeUpAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13f, 5.41f)
                lineToRelative(0.88f, 0.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(12.7f, 2.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(8.71f, 4.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineToRelative(0.88f, -0.88f)
                verticalLineToRelative(4.27f)
                arcToRelative(5f, 5f, 0f, true, false, 2f, 0f)
                verticalLineTo(5.41f)
                close()
            }
        }.build()
        return _SwipeUpAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeUpAlt: ImageVector? = null
