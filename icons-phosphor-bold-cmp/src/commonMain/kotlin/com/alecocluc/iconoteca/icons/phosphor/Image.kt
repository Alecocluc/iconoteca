package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Image: ImageVector
    get() {
        if (_Image != null) {
            return _Image!!
        }
        _Image = ImageVector.Builder(
            name = "Image",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 96f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 144f, 96f)
                close()
                moveToRelative(92f, -40f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, true, 40f, 36f)
                horizontalLineTo(216f)
                arcTo(20f, 20f, 0f, false, true, 236f, 56f)
                close()
                moveTo(44f, 60f)
                verticalLineToRelative(79.72f)
                lineToRelative(33.86f, -33.86f)
                arcToRelative(20f, 20f, 0f, false, true, 28.28f, 0f)
                lineTo(147.31f, 147f)
                lineToRelative(17.18f, -17.17f)
                arcToRelative(20f, 20f, 0f, false, true, 28.28f, 0f)
                lineTo(212f, 149.09f)
                verticalLineTo(60f)
                close()
                moveToRelative(0f, 136f)
                horizontalLineTo(162.34f)
                lineTo(92f, 125.66f)
                lineToRelative(-48f, 48f)
                close()
                moveToRelative(168f, 0f)
                verticalLineTo(183f)
                lineToRelative(-33.37f, -33.37f)
                lineTo(164.28f, 164f)
                lineToRelative(32f, 32f)
                close()
            }
        }.build()
        return _Image!!
    }

@Suppress("ObjectPropertyName")
private var _Image: ImageVector? = null
