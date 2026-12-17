package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberCircleSeven: ImageVector
    get() {
        if (_NumberCircleSeven != null) {
            return _NumberCircleSeven!!
        }
        _NumberCircleSeven = ImageVector.Builder(
            name = "NumberCircleSeven",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveTo(156.91f, 84.56f)
                arcToRelative(6f, 6f, 0f, false, true, 0.73f, 5.49f)
                lineToRelative(-32f, 88f)
                arcTo(6f, 6f, 0f, false, true, 120f, 182f)
                arcToRelative(6.15f, 6.15f, 0f, false, true, -2f, -0.36f)
                arcToRelative(6f, 6f, 0f, false, true, -3.59f, -7.69f)
                lineTo(143.43f, 94f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(48f)
                arcTo(6f, 6f, 0f, false, true, 156.91f, 84.56f)
                close()
            }
        }.build()
        return _NumberCircleSeven!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleSeven: ImageVector? = null
