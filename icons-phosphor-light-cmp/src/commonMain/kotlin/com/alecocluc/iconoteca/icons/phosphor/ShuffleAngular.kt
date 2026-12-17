package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ShuffleAngular: ImageVector
    get() {
        if (_ShuffleAngular != null) {
            return _ShuffleAngular!!
        }
        _ShuffleAngular = ImageVector.Builder(
            name = "ShuffleAngular",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.24f, 179.76f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-24f, 24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(217.52f, 190f)
                horizontalLineToRelative(-45.4f)
                arcToRelative(14.05f, 14.05f, 0f, false, true, -11.4f, -5.86f)
                lineTo(85.51f, 78.84f)
                arcTo(2f, 2f, 0f, false, false, 83.88f, 78f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(83.88f)
                arcToRelative(14.05f, 14.05f, 0f, false, true, 11.4f, 5.86f)
                lineToRelative(75.21f, 105.3f)
                arcToRelative(2f, 2f, 0f, false, false, 1.63f, 0.84f)
                horizontalLineToRelative(45.4f)
                lineToRelative(-13.76f, -13.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                close()
                moveToRelative(-92.07f, -74.4f)
                arcToRelative(6f, 6f, 0f, false, false, 8.37f, -1.4f)
                lineToRelative(18f, -25.12f)
                arcToRelative(2f, 2f, 0f, false, true, 1.63f, -0.84f)
                horizontalLineToRelative(45.4f)
                lineTo(203.76f, 91.76f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineToRelative(24f, -24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -8.48f)
                lineToRelative(-24f, -24f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineTo(217.52f, 66f)
                horizontalLineToRelative(-45.4f)
                arcToRelative(14.05f, 14.05f, 0f, false, false, -11.4f, 5.86f)
                lineTo(142.78f, 97f)
                arcTo(6f, 6f, 0f, false, false, 144.17f, 105.36f)
                close()
                moveToRelative(-32.34f, 45.28f)
                arcToRelative(6f, 6f, 0f, false, false, -8.37f, 1.4f)
                lineTo(85.51f, 177.16f)
                arcToRelative(2f, 2f, 0f, false, true, -1.63f, 0.84f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(83.88f)
                arcToRelative(14.05f, 14.05f, 0f, false, false, 11.4f, -5.86f)
                lineTo(113.22f, 159f)
                arcTo(6f, 6f, 0f, false, false, 111.83f, 150.64f)
                close()
            }
        }.build()
        return _ShuffleAngular!!
    }

@Suppress("ObjectPropertyName")
private var _ShuffleAngular: ImageVector? = null
