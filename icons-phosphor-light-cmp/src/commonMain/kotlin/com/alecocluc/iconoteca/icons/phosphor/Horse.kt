package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Horse: ImageVector
    get() {
        if (_Horse != null) {
            return _Horse!!
        }
        _Horse = ImageVector.Builder(
            name = "Horse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(134f, 100f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 134f, 100f)
                close()
                moveToRelative(96f, 29.45f)
                arcTo(102.29f, 102.29f, 0f, false, true, 130.06f, 230f)
                lineToRelative(-2.13f, 0f)
                arcTo(101.33f, 101.33f, 0f, false, true, 60f, 204.47f)
                arcToRelative(6f, 6f, 0f, true, true, 8f, -8.94f)
                arcToRelative(87.12f, 87.12f, 0f, false, false, 22.09f, 14.39f)
                lineToRelative(29f, -39.89f)
                curveToRelative(-23.93f, -11.37f, -50.18f, -6.93f, -64.8f, -4.45f)
                arcToRelative(29.84f, 29.84f, 0f, false, true, -29.38f, -12f)
                arcToRelative(3.62f, 3.62f, 0f, false, true, -0.22f, -0.32f)
                lineToRelative(-13.79f, -22f)
                arcToRelative(6f, 6f, 0f, false, true, 1.95f, -8.29f)
                lineTo(114f, 60.65f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(8f)
                arcTo(102f, 102f, 0f, false, true, 230f, 129.45f)
                close()
                moveToRelative(-12f, -0.17f)
                arcTo(90f, 90f, 0f, false, false, 128f, 38f)
                horizontalLineToRelative(-2f)
                verticalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, true, -2.86f, 5.11f)
                lineTo(24.29f, 129.94f)
                lineToRelative(10.47f, 16.74f)
                arcToRelative(17.91f, 17.91f, 0f, false, false, 17.54f, 7.06f)
                curveToRelative(15.82f, -2.67f, 48.42f, -8.18f, 77.23f, 8.22f)
                arcTo(42f, 42f, 0f, false, false, 170f, 120f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                arcToRelative(54.06f, 54.06f, 0f, false, true, -50.87f, 53.9f)
                lineToRelative(-29.36f, 40.37f)
                arcTo(92.83f, 92.83f, 0f, false, false, 129.82f, 218f)
                arcTo(90.28f, 90.28f, 0f, false, false, 218f, 129.28f)
                close()
            }
        }.build()
        return _Horse!!
    }

@Suppress("ObjectPropertyName")
private var _Horse: ImageVector? = null
