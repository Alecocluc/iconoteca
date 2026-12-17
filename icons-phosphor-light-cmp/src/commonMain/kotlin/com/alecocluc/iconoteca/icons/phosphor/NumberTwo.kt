package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberTwo: ImageVector
    get() {
        if (_NumberTwo != null) {
            return _NumberTwo!!
        }
        _NumberTwo = ImageVector.Builder(
            name = "NumberTwo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(174f, 208f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, -4.8f, -9.6f)
                lineToRelative(72f, -95.92f)
                arcToRelative(34f, 34f, 0f, false, false, -31.88f, -54.14f)
                arcTo(34.1f, 34.1f, 0f, false, false, 96.83f, 74.41f)
                arcToRelative(6f, 6f, 0f, false, true, -11f, -4.81f)
                arcToRelative(46.47f, 46.47f, 0f, false, true, 5.43f, -9.28f)
                arcToRelative(46f, 46f, 0f, false, true, 73.48f, 55.37f)
                lineTo(100f, 202f)
                horizontalLineToRelative(68f)
                arcTo(6f, 6f, 0f, false, true, 174f, 208f)
                close()
            }
        }.build()
        return _NumberTwo!!
    }

@Suppress("ObjectPropertyName")
private var _NumberTwo: ImageVector? = null
