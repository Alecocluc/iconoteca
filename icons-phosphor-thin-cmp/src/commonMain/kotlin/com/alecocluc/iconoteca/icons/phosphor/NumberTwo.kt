package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberTwo: ImageVector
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
                moveTo(172f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, -3.2f, -6.4f)
                lineToRelative(71.94f, -95.92f)
                arcTo(36f, 36f, 0f, true, false, 99.25f, 66.34f)
                arcTo(36.62f, 36.62f, 0f, false, false, 95f, 73.61f)
                arcToRelative(4f, 4f, 0f, false, true, -7.33f, -3.21f)
                arcToRelative(44.42f, 44.42f, 0f, false, true, 5.2f, -8.87f)
                arcToRelative(44f, 44f, 0f, false, true, 70.28f, 53f)
                lineTo(96f, 204f)
                horizontalLineToRelative(72f)
                arcTo(4f, 4f, 0f, false, true, 172f, 208f)
                close()
            }
        }.build()
        return _NumberTwo!!
    }

@Suppress("ObjectPropertyName")
private var _NumberTwo: ImageVector? = null
