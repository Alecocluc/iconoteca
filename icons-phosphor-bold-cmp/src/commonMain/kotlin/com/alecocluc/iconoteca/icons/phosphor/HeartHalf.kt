package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HeartHalf: ImageVector
    get() {
        if (_HeartHalf != null) {
            return _HeartHalf!!
        }
        _HeartHalf = ImageVector.Builder(
            name = "HeartHalf",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(170.21f, 52.72f)
                arcToRelative(12f, 12f, 0f, false, false, -4.42f, -23.59f)
                curveTo(150.5f, 32f, 137.49f, 39.2f, 128.08f, 49.66f)
                curveTo(116f, 36f, 98.14f, 28f, 78f, 28f)
                arcTo(66.08f, 66.08f, 0f, false, false, 12f, 94f)
                curveToRelative(0f, 31f, 18.91f, 63f, 56.2f, 94.87f)
                arcToRelative(342.69f, 342.69f, 0f, false, false, 54.11f, 37.7f)
                arcTo(12.1f, 12.1f, 0f, false, false, 128f, 228f)
                arcToRelative(11.92f, 11.92f, 0f, false, false, 5.68f, -1.46f)
                verticalLineToRelative(0f)
                arcTo(339.75f, 339.75f, 0f, false, false, 175.32f, 199f)
                arcToRelative(12f, 12f, 0f, false, false, -14.64f, -19f)
                curveToRelative(-7.48f, 5.76f, -14.63f, 10.72f, -20.68f, 14.68f)
                verticalLineTo(74.55f)
                curveTo(145.43f, 63.23f, 156.31f, 55.32f, 170.21f, 52.72f)
                close()
                moveTo(116f, 194.66f)
                arcToRelative(318.88f, 318.88f, 0f, false, true, -32.51f, -24.3f)
                curveTo(61.82f, 151.77f, 36f, 123.42f, 36f, 94f)
                arcTo(42f, 42f, 0f, false, true, 78f, 52f)
                curveToRelative(17f, 0f, 31.35f, 8.57f, 38f, 22.52f)
                close()
                moveTo(233f, 99.93f)
                arcToRelative(12f, 12f, 0f, false, true, -13.25f, -10.61f)
                arcToRelative(41.89f, 41.89f, 0f, false, false, -18.41f, -30.25f)
                arcToRelative(12f, 12f, 0f, false, true, 13.34f, -20f)
                arcTo(65.84f, 65.84f, 0f, false, true, 243.6f, 86.68f)
                arcTo(12f, 12f, 0f, false, true, 233f, 99.93f)
                close()
                moveToRelative(1f, 33.42f)
                curveToRelative(-5.84f, 11.72f, -14.33f, 23.63f, -25.23f, 35.43f)
                arcToRelative(12f, 12f, 0f, false, true, -17.62f, -16.29f)
                curveToRelative(9.36f, -10.13f, 16.55f, -20.17f, 21.38f, -29.84f)
                arcTo(12f, 12f, 0f, true, true, 234f, 133.35f)
                close()
            }
        }.build()
        return _HeartHalf!!
    }

@Suppress("ObjectPropertyName")
private var _HeartHalf: ImageVector? = null
