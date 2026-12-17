package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MarkerCircle: ImageVector
    get() {
        if (_MarkerCircle != null) {
            return _MarkerCircle!!
        }
        _MarkerCircle = ImageVector.Builder(
            name = "MarkerCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204.37f, 51.6f)
                arcTo(108.08f, 108.08f, 0f, true, false, 236f, 128f)
                arcTo(108.09f, 108.09f, 0f, false, false, 204.37f, 51.6f)
                close()
                moveTo(108f, 140f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(16f)
                horizontalLineTo(108f)
                close()
                moveTo(92f, 203.92f)
                verticalLineTo(180f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(23.9f)
                arcTo(84.33f, 84.33f, 0f, false, true, 92f, 203.92f)
                close()
                moveToRelative(96f, -17.13f)
                verticalLineTo(176f)
                arcToRelative(20f, 20f, 0f, false, false, -16f, -19.6f)
                verticalLineTo(136f)
                arcToRelative(20f, 20f, 0f, false, false, -14.85f, -19.31f)
                lineTo(147.27f, 81.2f)
                arcToRelative(20f, 20f, 0f, false, false, -38.54f, 0f)
                lineToRelative(-9.88f, 35.49f)
                arcTo(20f, 20f, 0f, false, false, 84f, 136f)
                verticalLineToRelative(20.42f)
                arcTo(20f, 20f, 0f, false, false, 68f, 176f)
                verticalLineToRelative(10.77f)
                arcToRelative(84f, 84f, 0f, true, true, 120f, 0f)
                close()
            }
        }.build()
        return _MarkerCircle!!
    }

@Suppress("ObjectPropertyName")
private var _MarkerCircle: ImageVector? = null
