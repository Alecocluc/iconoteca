package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Boat: ImageVector
    get() {
        if (_Boat != null) {
            return _Boat!!
        }
        _Boat = ImageVector.Builder(
            name = "Boat",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(219.8f, 114.42f)
                lineTo(204f, 109.15f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(132f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(44f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 52f, 56f)
                verticalLineToRelative(53.15f)
                lineToRelative(-15.8f, 5.27f)
                arcToRelative(12f, 12f, 0f, false, false, -8.2f, 11.4f)
                verticalLineToRelative(34.27f)
                arcToRelative(4f, 4f, 0f, false, false, 0.15f, 1.1f)
                curveToRelative(15.11f, 52.94f, 83.57f, 71.34f, 97.14f, 74.5f)
                arcToRelative(12f, 12f, 0f, false, false, 5.42f, 0f)
                curveToRelative(13.57f, -3.16f, 82f, -21.56f, 97.14f, -74.5f)
                arcToRelative(4f, 4f, 0f, false, false, 0.15f, -1.1f)
                verticalLineTo(125.82f)
                arcTo(12f, 12f, 0f, false, false, 219.8f, 114.42f)
                close()
                moveTo(60f, 56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(50.48f)
                lineTo(129.27f, 84.21f)
                arcToRelative(4f, 4f, 0f, false, false, -2.54f, 0f)
                lineTo(60f, 106.48f)
                close()
                moveTo(220f, 159.53f)
                curveToRelative(-6f, 20.26f, -21.44f, 37.43f, -46f, 51f)
                arcToRelative(185.71f, 185.71f, 0f, false, true, -45.09f, 17.34f)
                arcToRelative(3.91f, 3.91f, 0f, false, true, -1.8f, 0f)
                arcTo(185.71f, 185.71f, 0f, false, true, 82f, 210.55f)
                curveTo(57.44f, 197f, 42f, 179.79f, 36f, 159.53f)
                verticalLineTo(125.82f)
                arcTo(4f, 4f, 0f, false, true, 38.74f, 122f)
                lineTo(124f, 93.55f)
                verticalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(93.55f)
                lineTo(217.26f, 122f)
                arcToRelative(4f, 4f, 0f, false, true, 2.74f, 3.81f)
                close()
            }
        }.build()
        return _Boat!!
    }

@Suppress("ObjectPropertyName")
private var _Boat: ImageVector? = null
