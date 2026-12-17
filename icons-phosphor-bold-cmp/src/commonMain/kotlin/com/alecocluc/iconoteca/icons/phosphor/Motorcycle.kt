package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Motorcycle: ImageVector
    get() {
        if (_Motorcycle != null) {
            return _Motorcycle!!
        }
        _Motorcycle = ImageVector.Builder(
            name = "Motorcycle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 112f)
                curveToRelative(-0.57f, 0f, -1.13f, 0f, -1.69f, 0f)
                lineToRelative(-3.5f, -11.8f)
                curveToRelative(1.71f, -0.15f, 3.44f, -0.24f, 5.19f, -0.24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(195.63f)
                lineToRelative(-8.12f, -27.41f)
                arcTo(12f, 12f, 0f, false, false, 176f, 40f)
                horizontalLineTo(144f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(23f)
                lineToRelative(3.56f, 12f)
                horizontalLineTo(152f)
                curveToRelative(-19.44f, 0f, -35.32f, 4.62f, -45.92f, 13.37f)
                arcToRelative(12f, 12f, 0f, false, true, -12.56f, 1.52f)
                curveToRelative(-13.13f, -6f, -57.19f, -25f, -61.65f, -26.89f)
                lineTo(26.6f, 61.76f)
                reflectiveCurveTo(22.4f, 60f, 20f, 60f)
                arcToRelative(12f, 12f, 0f, false, false, -4.61f, 23.08f)
                curveToRelative(1.72f, 0.73f, 43.67f, 18.5f, 68.2f, 29.66f)
                arcToRelative(36.25f, 36.25f, 0f, false, false, 15f, 3.23f)
                arcToRelative(35.78f, 35.78f, 0f, false, false, 22.78f, -8.09f)
                curveToRelative(5.74f, -4.73f, 15.58f, -7.48f, 27.89f, -7.84f)
                arcToRelative(84f, 84f, 0f, false, false, -24.4f, 48f)
                horizontalLineTo(94.48f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, 24f)
                horizontalLineTo(136f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcToRelative(60f, 60f, 0f, false, true, 31.8f, -52.94f)
                lineToRelative(3.5f, 11.8f)
                arcTo(48f, 48f, 0f, true, false, 208f, 112f)
                close()
                moveTo(48f, 172f)
                horizontalLineTo(68.77f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -24f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(160f, 12f)
                arcToRelative(24f, 24f, 0f, false, true, -17.4f, -40.5f)
                lineToRelative(5.89f, 19.91f)
                arcTo(12f, 12f, 0f, false, false, 208f, 172f)
                arcToRelative(12.28f, 12.28f, 0f, false, false, 3.41f, -0.49f)
                arcToRelative(12f, 12f, 0f, false, false, 8.1f, -14.92f)
                lineToRelative(-5.91f, -19.92f)
                arcTo(24f, 24f, 0f, false, true, 208f, 184f)
                close()
            }
        }.build()
        return _Motorcycle!!
    }

@Suppress("ObjectPropertyName")
private var _Motorcycle: ImageVector? = null
