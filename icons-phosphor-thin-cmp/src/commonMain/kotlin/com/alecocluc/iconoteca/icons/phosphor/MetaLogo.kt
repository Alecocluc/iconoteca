package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MetaLogo: ImageVector
    get() {
        if (_MetaLogo != null) {
            return _MetaLogo!!
        }
        _MetaLogo = ImageVector.Builder(
            name = "MetaLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 149.31f)
                curveToRelative(0f, 15.38f, -3f, 28.45f, -8.6f, 37.78f)
                curveToRelative(-6.67f, 11.06f, -17f, 16.91f, -30f, 16.91f)
                curveToRelative(-25.55f, 0f, -44.83f, -36f, -65.25f, -74.11f)
                curveTo(113.78f, 95.53f, 94.74f, 60f, 74f, 60f)
                curveTo(62.9f, 60f, 51.3f, 70.53f, 42.16f, 88.89f)
                arcTo(142.23f, 142.23f, 0f, false, false, 28f, 149.31f)
                curveToRelative(0f, 13.93f, 2.58f, 25.56f, 7.45f, 33.65f)
                curveToRelative(5.22f, 8.65f, 13f, 13f, 23.11f, 13f)
                curveToRelative(17.15f, 0f, 33.07f, -24.32f, 47.73f, -50.6f)
                arcToRelative(4f, 4f, 0f, true, true, 7f, 3.9f)
                curveTo(98.52f, 175.76f, 80.9f, 204f, 58.56f, 204f)
                curveToRelative(-12.93f, 0f, -23.29f, -5.85f, -30f, -16.91f)
                curveTo(23f, 177.76f, 20f, 164.69f, 20f, 149.31f)
                arcToRelative(150.73f, 150.73f, 0f, false, true, 15f, -64f)
                curveTo(45.69f, 63.83f, 59.54f, 52f, 74f, 52f)
                curveToRelative(25.54f, 0f, 44.83f, 36f, 65.25f, 74.11f)
                curveToRelative(18.41f, 34.36f, 37.44f, 69.89f, 58.2f, 69.89f)
                curveToRelative(10.12f, 0f, 17.89f, -4.39f, 23.11f, -13f)
                curveToRelative(4.87f, -8.09f, 7.45f, -19.72f, 7.45f, -33.65f)
                arcToRelative(142.23f, 142.23f, 0f, false, false, -14.16f, -60.42f)
                curveTo(204.7f, 70.53f, 193.1f, 60f, 182f, 60f)
                curveToRelative(-9.75f, 0f, -20.15f, 8f, -31.78f, 24.57f)
                arcToRelative(4f, 4f, 0f, false, true, -6.54f, -4.6f)
                curveToRelative(13.42f, -19.08f, 25.6f, -28f, 38.32f, -28f)
                curveToRelative(14.45f, 0f, 28.3f, 11.83f, 39f, 33.32f)
                arcTo(150.73f, 150.73f, 0f, false, true, 236f, 149.31f)
                close()
            }
        }.build()
        return _MetaLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MetaLogo: ImageVector? = null
