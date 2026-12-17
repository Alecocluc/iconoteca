package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FlagCheckered: ImageVector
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
                moveTo(218.49f, 42.5f)
                arcToRelative(6f, 6f, 0f, false, false, -6.42f, 0.92f)
                curveToRelative(-29f, 25.11f, -53.28f, 13.08f, -81.41f, -0.84f)
                curveToRelative(-27.92f, -13.82f, -59.57f, -29.49f, -94.59f, 0.84f)
                arcTo(6f, 6f, 0f, false, false, 34f, 48f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(170.78f)
                curveToRelative(28.08f, -22.79f, 51.88f, -11f, 79.34f, 2.59f)
                curveToRelative(27.92f, 13.82f, 59.58f, 29.48f, 94.59f, -0.85f)
                arcTo(6f, 6f, 0f, false, false, 222f, 168f)
                verticalLineTo(48f)
                arcTo(6f, 6f, 0f, false, false, 218.49f, 42.5f)
                close()
                moveTo(210f, 60f)
                verticalLineToRelative(49.2f)
                curveToRelative(-15.53f, 12.6f, -29.75f, 14.65f, -44f, 11.65f)
                verticalLineTo(68.88f)
                curveTo(180f, 71.33f, 194.64f, 69.78f, 210f, 60f)
                close()
                moveToRelative(-56f, 5.87f)
                verticalLineToRelative(51.4f)
                curveToRelative(-7.6f, -2.85f, -15.31f, -6.66f, -23.34f, -10.64f)
                curveTo(121.5f, 102.06f, 112f, 97.33f, 102f, 94.09f)
                verticalLineTo(42.71f)
                arcToRelative(255.17f, 255.17f, 0f, false, true, 23.34f, 10.63f)
                curveTo(134.5f, 57.87f, 144.05f, 62.59f, 154f, 65.83f)
                close()
                moveTo(90f, 39.13f)
                verticalLineTo(91f)
                curveToRelative(-14f, -2.45f, -28.64f, -0.89f, -44f, 8.93f)
                verticalLineTo(50.75f)
                curveTo(61.53f, 38.15f, 75.75f, 36.13f, 90f, 39.13f)
                close()
                moveTo(78.63f, 146f)
                curveTo(68.13f, 146f, 57.24f, 148.79f, 46f, 156f)
                verticalLineTo(114.79f)
                curveToRelative(15.53f, -12.61f, 29.75f, -14.65f, 44f, -11.65f)
                verticalLineToRelative(43.93f)
                arcTo(66.32f, 66.32f, 0f, false, false, 78.63f, 146f)
                close()
                moveTo(102f, 150.11f)
                verticalLineTo(106.72f)
                curveToRelative(7.6f, 2.84f, 15.31f, 6.66f, 23.34f, 10.63f)
                curveToRelative(9.16f, 4.53f, 18.71f, 9.26f, 28.66f, 12.5f)
                verticalLineToRelative(43.39f)
                curveToRelative(-7.6f, -2.85f, -15.31f, -6.66f, -23.34f, -10.63f)
                curveTo(121.5f, 158.07f, 112f, 153.35f, 102f, 150.11f)
                close()
                moveToRelative(64f, 26.7f)
                verticalLineTo(132.89f)
                arcToRelative(66.32f, 66.32f, 0f, false, false, 11.37f, 1f)
                curveToRelative(10.5f, 0f, 21.39f, -2.78f, 32.63f, -10f)
                verticalLineToRelative(41.23f)
                curveTo(194.47f, 177.79f, 180.25f, 179.81f, 166f, 176.81f)
                close()
            }
        }.build()
        return _FlagCheckered!!
    }

@Suppress("ObjectPropertyName")
private var _FlagCheckered: ImageVector? = null
