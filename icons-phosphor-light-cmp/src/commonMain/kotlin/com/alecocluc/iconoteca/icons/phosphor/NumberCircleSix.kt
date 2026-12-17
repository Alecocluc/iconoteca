package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberCircleSix: ImageVector
    get() {
        if (_NumberCircleSix != null) {
            return _NumberCircleSix!!
        }
        _NumberCircleSix = ImageVector.Builder(
            name = "NumberCircleSix",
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
                moveToRelative(0f, -104f)
                arcToRelative(34.5f, 34.5f, 0f, false, false, -5.6f, 0.47f)
                lineToRelative(18.75f, -31.39f)
                arcToRelative(6f, 6f, 0f, false, false, -10.3f, -6.16f)
                lineToRelative(-32.24f, 54f)
                arcTo(34f, 34f, 0f, true, false, 128f, 114f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(22f, 22f, 0f, true, true, 22f, -22f)
                arcTo(22f, 22f, 0f, false, true, 128f, 170f)
                close()
            }
        }.build()
        return _NumberCircleSix!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleSix: ImageVector? = null
