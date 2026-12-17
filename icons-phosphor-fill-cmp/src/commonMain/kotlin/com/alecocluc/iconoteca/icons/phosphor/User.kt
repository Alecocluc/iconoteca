package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.User: ImageVector
    get() {
        if (_User != null) {
            return _User!!
        }
        _User = ImageVector.Builder(
            name = "User",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.93f, 220f)
                arcToRelative(8f, 8f, 0f, false, true, -6.93f, 4f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -6.92f, -12f)
                curveToRelative(15.23f, -26.33f, 38.7f, -45.21f, 66.09f, -54.16f)
                arcToRelative(72f, 72f, 0f, true, true, 73.66f, 0f)
                curveToRelative(27.39f, 8.95f, 50.86f, 27.83f, 66.09f, 54.16f)
                arcTo(8f, 8f, 0f, false, true, 230.93f, 220f)
                close()
            }
        }.build()
        return _User!!
    }

@Suppress("ObjectPropertyName")
private var _User: ImageVector? = null
