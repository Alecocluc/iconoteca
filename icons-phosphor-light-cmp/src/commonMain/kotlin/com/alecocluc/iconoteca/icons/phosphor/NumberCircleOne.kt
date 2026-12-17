package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberCircleOne: ImageVector
    get() {
        if (_NumberCircleOne != null) {
            return _NumberCircleOne!!
        }
        _NumberCircleOne = ImageVector.Builder(
            name = "NumberCircleOne",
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
                moveTo(138f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(91.21f)
                lineTo(111.33f, 101f)
                arcToRelative(6f, 6f, 0f, false, true, -6.66f, -10f)
                lineToRelative(24f, -16f)
                arcTo(6f, 6f, 0f, false, true, 138f, 80f)
                close()
            }
        }.build()
        return _NumberCircleOne!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleOne: ImageVector? = null
