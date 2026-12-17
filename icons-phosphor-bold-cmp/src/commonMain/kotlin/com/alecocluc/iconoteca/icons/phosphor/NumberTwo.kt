package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberTwo: ImageVector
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
                moveTo(180f, 208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, -9.6f, -19.2f)
                lineToRelative(71.95f, -95.92f)
                arcToRelative(28f, 28f, 0f, true, false, -48f, -28.06f)
                arcToRelative(12f, 12f, 0f, false, true, -22f, -9.62f)
                arcToRelative(52.32f, 52.32f, 0f, false, true, 6.13f, -10.49f)
                arcToRelative(52f, 52f, 0f, false, true, 83.06f, 62.59f)
                lineTo(112f, 196f)
                horizontalLineToRelative(56f)
                arcTo(12f, 12f, 0f, false, true, 180f, 208f)
                close()
            }
        }.build()
        return _NumberTwo!!
    }

@Suppress("ObjectPropertyName")
private var _NumberTwo: ImageVector? = null
