package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.RocketLaunch: ImageVector
    get() {
        if (_RocketLaunch != null) {
            return _RocketLaunch!!
        }
        _RocketLaunch = ImageVector.Builder(
            name = "RocketLaunch",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.85f, 46.89f)
                arcToRelative(20f, 20f, 0f, false, false, -18.74f, -18.74f)
                curveToRelative(-13.13f, -0.77f, -46.65f, 0.42f, -74.48f, 28.24f)
                lineTo(131f, 60f)
                horizontalLineTo(74.36f)
                arcToRelative(19.83f, 19.83f, 0f, false, false, -14.14f, 5.86f)
                lineTo(25.87f, 100.19f)
                arcToRelative(20f, 20f, 0f, false, false, 11.35f, 33.95f)
                lineToRelative(37.14f, 5.18f)
                lineToRelative(42.32f, 42.32f)
                lineToRelative(5.19f, 37.18f)
                arcTo(19.88f, 19.88f, 0f, false, false, 135.34f, 235f)
                arcToRelative(20.13f, 20.13f, 0f, false, false, 6.37f, 1f)
                arcToRelative(19.9f, 19.9f, 0f, false, false, 14.1f, -5.87f)
                lineToRelative(34.34f, -34.35f)
                arcTo(19.85f, 19.85f, 0f, false, false, 196f, 181.64f)
                verticalLineTo(125f)
                lineToRelative(3.6f, -3.59f)
                curveTo(227.43f, 93.54f, 228.62f, 60f, 227.85f, 46.89f)
                close()
                moveTo(76f, 84f)
                horizontalLineToRelative(31f)
                lineTo(75.75f, 115.28f)
                lineToRelative(-27.23f, -3.8f)
                close()
                moveTo(151.6f, 73.37f)
                arcTo(72.27f, 72.27f, 0f, false, true, 204f, 52f)
                arcToRelative(72.17f, 72.17f, 0f, false, true, -21.38f, 52.41f)
                lineTo(128f, 159f)
                lineTo(97f, 128f)
                close()
                moveTo(172f, 180f)
                lineToRelative(-27.49f, 27.49f)
                lineToRelative(-3.8f, -27.23f)
                lineTo(172f, 149f)
                close()
                moveToRelative(-71.67f, 21.62f)
                curveTo(91.67f, 213.65f, 74.16f, 228f, 40f, 228f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                curveToRelative(0f, -34.15f, 14.35f, -51.66f, 26.39f, -60.33f)
                arcToRelative(12f, 12f, 0f, false, true, 14f, 19.47f)
                curveToRelative(-6f, 4.31f, -12.89f, 12.5f, -15.42f, 27.87f)
                curveToRelative(15.37f, -2.53f, 23.56f, -9.44f, 27.87f, -15.42f)
                arcToRelative(12f, 12f, 0f, true, true, 19.47f, 14f)
                close()
            }
        }.build()
        return _RocketLaunch!!
    }

@Suppress("ObjectPropertyName")
private var _RocketLaunch: ImageVector? = null
