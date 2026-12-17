package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SwipeRightAlt: ImageVector
    get() {
        if (_SwipeRightAlt != null) {
            return _SwipeRightAlt!!
        }
        _SwipeRightAlt = ImageVector.Builder(
            name = "SwipeRightAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.9f, 11f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4.27f)
                lineToRelative(-0.88f, 0.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineToRelative(2.59f, -2.59f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineTo(18.7f, 8.7f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(0.88f, 0.89f)
                horizontalLineTo(13.9f)
                close()
            }
        }.build()
        return _SwipeRightAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeRightAlt: ImageVector? = null
