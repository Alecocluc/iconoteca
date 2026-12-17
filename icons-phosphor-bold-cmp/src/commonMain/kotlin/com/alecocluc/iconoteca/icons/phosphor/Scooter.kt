package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Scooter: ImageVector
    get() {
        if (_Scooter != null) {
            return _Scooter!!
        }
        _Scooter = ImageVector.Builder(
            name = "Scooter",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 132f)
                lineToRelative(-0.68f, 0f)
                lineTo(197.94f, 91.89f)
                verticalLineToRelative(0f)
                lineTo(179.38f, 36.21f)
                arcTo(12f, 12f, 0f, false, false, 168f, 28f)
                horizontalLineTo(136f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(23.35f)
                lineToRelative(13.77f, 41.3f)
                lineToRelative(-55f, 70.7f)
                horizontalLineTo(83.2f)
                arcToRelative(40f, 40f, 0f, true, false, -2.55f, 24f)
                horizontalLineTo(124f)
                arcToRelative(12f, 12f, 0f, false, false, 9.47f, -4.63f)
                lineToRelative(48.77f, -62.7f)
                lineToRelative(6.32f, 19f)
                arcTo(40f, 40f, 0f, true, false, 212f, 132f)
                close()
                moveTo(44f, 188f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 44f, 188f)
                close()
                moveToRelative(168f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 212f, 188f)
                close()
            }
        }.build()
        return _Scooter!!
    }

@Suppress("ObjectPropertyName")
private var _Scooter: ImageVector? = null
