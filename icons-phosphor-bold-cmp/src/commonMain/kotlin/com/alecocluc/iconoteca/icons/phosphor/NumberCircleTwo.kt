package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberCircleTwo: ImageVector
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
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveToRelative(28.75f, -86.33f)
                lineTo(128f, 164f)
                horizontalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, -9.6f, -19.2f)
                lineToRelative(43.17f, -57.56f)
                arcTo(12f, 12f, 0f, true, false, 116.68f, 100f)
                arcToRelative(12f, 12f, 0f, false, true, -22.63f, -8f)
                arcToRelative(36.3f, 36.3f, 0f, false, true, 5.2f, -9.67f)
                arcToRelative(36f, 36f, 0f, false, true, 57.5f, 43.34f)
                close()
            }
        }.build()
        return _NumberCircleTwo!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleTwo: ImageVector? = null
