package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberCircleOne: ImageVector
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
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveTo(144f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(102.42f)
                lineTo(114.66f, 106f)
                arcToRelative(12f, 12f, 0f, false, true, -13.32f, -20f)
                lineToRelative(24f, -16f)
                arcTo(12f, 12f, 0f, false, true, 144f, 80f)
                close()
            }
        }.build()
        return _NumberCircleOne!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleOne: ImageVector? = null
