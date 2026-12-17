package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Butterfly: ImageVector
    get() {
        if (_Butterfly != null) {
            return _Butterfly!!
        }
        _Butterfly = ImageVector.Builder(
            name = "Butterfly",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.1f, 51.71f)
                curveTo(226.09f, 45.27f, 218.64f, 42f, 209f, 42f)
                curveToRelative(-16.33f, 0f, -37.41f, 11.06f, -56.4f, 29.59f)
                arcTo(132f, 132f, 0f, false, false, 134f, 93.94f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(93.94f)
                arcToRelative(132f, 132f, 0f, false, false, -18.54f, -22.35f)
                curveTo(84.49f, 53.06f, 63.4f, 42f, 47.07f, 42f)
                curveToRelative(-9.69f, 0f, -17.14f, 3.27f, -22.15f, 9.71f)
                curveToRelative(-5.53f, 7.11f, -7.71f, 17.69f, -6.66f, 32.34f)
                curveToRelative(0.91f, 12.73f, 4.12f, 26.53f, 6.81f, 37.13f)
                curveToRelative(6.28f, 24.74f, 20.77f, 33f, 31.78f, 35.68f)
                arcTo(42f, 42f, 0f, true, false, 128f, 201.62f)
                arcToRelative(42f, 42f, 0f, true, false, 71.16f, -44.76f)
                curveToRelative(11f, -2.63f, 25.5f, -10.94f, 31.78f, -35.68f)
                curveTo(237.55f, 95.21f, 242.72f, 66.65f, 231.1f, 51.71f)
                close()
                moveTo(92f, 210f)
                arcToRelative(30.12f, 30.12f, 0f, false, true, -3.34f, -60f)
                arcTo(6f, 6f, 0f, false, false, 87.35f, 138f)
                arcToRelative(41.71f, 41.71f, 0f, false, false, -20.28f, 8f)
                curveToRelative(-9f, 0.31f, -24.12f, -3.16f, -30.37f, -27.76f)
                curveToRelative(-3.25f, -12.81f, -11.89f, -46.83f, -2.31f, -59.15f)
                curveTo(37.05f, 55.66f, 41.2f, 54f, 47.07f, 54f)
                curveToRelative(12.88f, 0f, 31.72f, 10.28f, 48f, 26.18f)
                curveTo(111.69f, 96.39f, 122f, 114.59f, 122f, 127.67f)
                verticalLineTo(180f)
                arcTo(30f, 30f, 0f, false, true, 92f, 210f)
                close()
                moveToRelative(127.31f, -91.77f)
                curveTo(213.07f, 142.83f, 198f, 146.29f, 189f, 146f)
                arcToRelative(41.62f, 41.62f, 0f, false, false, -20.28f, -8f)
                arcTo(6f, 6f, 0f, true, false, 167.36f, 150f)
                arcTo(30.11f, 30.11f, 0f, true, true, 134f, 180f)
                verticalLineTo(127.67f)
                curveToRelative(0f, -13.08f, 10.32f, -31.28f, 26.93f, -47.49f)
                curveTo(177.23f, 64.28f, 196.07f, 54f, 209f, 54f)
                curveToRelative(5.87f, 0f, 10f, 1.66f, 12.68f, 5.08f)
                curveTo(231.21f, 71.4f, 222.57f, 105.42f, 219.32f, 118.23f)
                close()
            }
        }.build()
        return _Butterfly!!
    }

@Suppress("ObjectPropertyName")
private var _Butterfly: ImageVector? = null
