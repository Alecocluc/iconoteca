package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Scooter: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(72f, 172f)
                arcToRelative(28f, 28f, 0f, true, true, -28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 72f, 172f)
                close()
                moveToRelative(140f, -28f)
                arcToRelative(28f, 28f, 0f, true, false, 28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 212f, 144f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 136f)
                curveToRelative(-1.18f, 0f, -2.35f, 0.06f, -3.51f, 0.17f)
                lineToRelative(-10.75f, -32.25f)
                verticalLineToRelative(0f)
                lineTo(175.59f, 37.47f)
                arcTo(8f, 8f, 0f, false, false, 168f, 32f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(26.23f)
                lineToRelative(19f, 56.87f)
                lineTo(132.09f, 168f)
                horizontalLineTo(79.77f)
                arcToRelative(36f, 36f, 0f, true, false, -1.83f, 16f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, 6.31f, -3.09f)
                lineToRelative(45f, -57.8f)
                lineToRelative(6f, 18.13f)
                arcTo(36f, 36f, 0f, true, false, 212f, 136f)
                close()
                moveTo(44f, 192f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 44f, 192f)
                close()
                moveToRelative(168f, 0f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 212f, 192f)
                close()
            }
        }.build()
        return _Scooter!!
    }

@Suppress("ObjectPropertyName")
private var _Scooter: ImageVector? = null
