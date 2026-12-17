package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberCircleEight: ImageVector
    get() {
        if (_NumberCircleEight != null) {
            return _NumberCircleEight!!
        }
        _NumberCircleEight = ImageVector.Builder(
            name = "NumberCircleEight",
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
                moveToRelative(18.57f, -94.46f)
                arcToRelative(30f, 30f, 0f, true, false, -37.14f, 0f)
                arcToRelative(34f, 34f, 0f, true, false, 37.14f, 0f)
                close()
                moveTo(110f, 100f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 110f, 100f)
                close()
                moveToRelative(18f, 74f)
                arcToRelative(22f, 22f, 0f, true, true, 22f, -22f)
                arcTo(22f, 22f, 0f, false, true, 128f, 174f)
                close()
            }
        }.build()
        return _NumberCircleEight!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleEight: ImageVector? = null
