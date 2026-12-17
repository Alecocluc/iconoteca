package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FlagCheckered: ImageVector
    get() {
        if (_FlagCheckered != null) {
            return _FlagCheckered!!
        }
        _FlagCheckered = ImageVector.Builder(
            name = "FlagCheckered",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221f, 37f)
                arcToRelative(12f, 12f, 0f, false, false, -12.85f, 1.84f)
                curveToRelative(-24.71f, 21.41f, -44.53f, 13.31f, -74.82f, -1.68f)
                curveTo(105.19f, 23.27f, 70.17f, 5.94f, 32.14f, 38.88f)
                arcTo(12f, 12f, 0f, false, false, 28f, 48f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(173.71f)
                curveToRelative(22.84f, -17.13f, 42.1f, -9.11f, 70.68f, 5f)
                curveToRelative(16.23f, 8f, 34.74f, 17.2f, 54.8f, 17.2f)
                curveToRelative(14.72f, 0f, 30.28f, -4.94f, 46.38f, -18.88f)
                arcTo(12f, 12f, 0f, false, false, 228f, 168f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 221f, 37f)
                close()
                moveTo(177.48f, 75.91f)
                arcTo(63f, 63f, 0f, false, false, 204f, 70.08f)
                verticalLineToRelative(36.16f)
                curveToRelative(-11f, 8.25f, -21.2f, 10.66f, -32f, 9.36f)
                verticalLineTo(75.66f)
                curveTo(173.81f, 75.81f, 175.64f, 75.91f, 177.48f, 75.91f)
                close()
                moveTo(148f, 70.08f)
                verticalLineToRelative(38.09f)
                curveToRelative(-4.64f, -2f, -9.5f, -4.4f, -14.68f, -7f)
                arcTo(255.21f, 255.21f, 0f, false, false, 108f, 89.83f)
                verticalLineTo(51.75f)
                curveToRelative(4.64f, 2f, 9.5f, 4.4f, 14.68f, 7f)
                arcTo(252.91f, 252.91f, 0f, false, false, 148f, 70.08f)
                close()
                moveTo(84f, 44.32f)
                verticalLineTo(84.24f)
                arcToRelative(63.33f, 63.33f, 0f, false, false, -32f, 5.61f)
                verticalLineTo(53.68f)
                curveTo(63f, 45.42f, 73.2f, 43f, 84f, 44.32f)
                close()
                moveTo(78.52f, 140f)
                arcTo(63f, 63f, 0f, false, false, 52f, 145.86f)
                verticalLineTo(117.71f)
                curveToRelative(11f, -8.26f, 21.2f, -10.67f, 32f, -9.37f)
                verticalLineToRelative(31.94f)
                curveTo(82.19f, 140.13f, 80.36f, 140f, 78.52f, 140f)
                close()
                moveTo(108f, 145.86f)
                verticalLineTo(115.77f)
                curveToRelative(4.64f, 2f, 9.5f, 4.4f, 14.68f, 7f)
                arcTo(252.91f, 252.91f, 0f, false, false, 148f, 134.1f)
                verticalLineToRelative(30.09f)
                curveToRelative(-4.64f, -2.05f, -9.5f, -4.4f, -14.68f, -7f)
                arcTo(250.66f, 250.66f, 0f, false, false, 108f, 145.86f)
                close()
                moveToRelative(64f, 25.76f)
                verticalLineTo(139.68f)
                curveToRelative(1.81f, 0.14f, 3.64f, 0.24f, 5.48f, 0.24f)
                arcTo(62.85f, 62.85f, 0f, false, false, 204f, 134.07f)
                verticalLineToRelative(28.19f)
                curveTo(193f, 170.52f, 182.8f, 172.92f, 172f, 171.62f)
                close()
            }
        }.build()
        return _FlagCheckered!!
    }

@Suppress("ObjectPropertyName")
private var _FlagCheckered: ImageVector? = null
