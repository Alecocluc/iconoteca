package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Open3d: ImageVector
    get() {
        if (_Open3d != null) {
            return _Open3d!!
        }
        _Open3d = ImageVector.Builder(
            name = "Open3d",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.998f, 1.606f)
                lineTo(0f, 12f)
                lineToRelative(5.998f, 10.394f)
                horizontalLineToRelative(2.094f)
                lineToRelative(1.954f, -3.383f)
                horizontalLineTo(7.952f)
                lineTo(4.06f, 12.268f)
                horizontalLineToRelative(8.149f)
                lineToRelative(3.56f, 6.157f)
                lineTo(19.483f, 12f)
                lineToRelative(-3.715f, -6.444f)
                lineToRelative(-3.56f, 6.18f)
                horizontalLineTo(4.055f)
                lineToRelative(3.893f, -6.747f)
                horizontalLineToRelative(2.098f)
                lineTo(8.088f, 1.606f)
                close()
                moveToRelative(2.71f, 0f)
                lineToRelative(1.954f, 3.383f)
                horizontalLineToRelative(5.386f)
                lineTo(20.096f, 12f)
                lineToRelative(-4.044f, 7.011f)
                horizontalLineToRelative(-5.394f)
                lineToRelative(-1.954f, 3.383f)
                horizontalLineToRelative(9.294f)
                lineToRelative(0.488f, -0.847f)
                lineTo(24f, 12f)
                lineTo(18.002f, 1.606f)
                close()
            }
        }.build()
        return _Open3d!!
    }

@Suppress("ObjectPropertyName")
private var _Open3d: ImageVector? = null
