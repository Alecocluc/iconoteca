package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberCircleTwo: ImageVector
    get() {
        if (_NumberCircleTwo != null) {
            return _NumberCircleTwo!!
        }
        _NumberCircleTwo = ImageVector.Builder(
            name = "NumberCircleTwo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveToRelative(22.36f, -99.15f)
                lineTo(112f, 172f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, -3.2f, -6.4f)
                lineTo(144f, 116f)
                arcTo(20f, 20f, 0f, false, false, 140f, 88f)
                arcTo(20f, 20f, 0f, false, false, 112f, 92f)
                arcToRelative(20.08f, 20.08f, 0f, false, false, -2.89f, 5.37f)
                arcToRelative(4f, 4f, 0f, false, true, -7.55f, -2.66f)
                arcToRelative(28.19f, 28.19f, 0f, false, true, 4f, -7.52f)
                arcToRelative(28f, 28f, 0f, true, true, 44.72f, 33.7f)
                close()
            }
        }.build()
        return _NumberCircleTwo!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleTwo: ImageVector? = null
