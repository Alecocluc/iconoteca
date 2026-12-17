package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.EarSlash: ImageVector
    get() {
        if (_EarSlash != null) {
            return _EarSlash!!
        }
        _EarSlash = ImageVector.Builder(
            name = "EarSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(51f, 37.31f)
                arcTo(4f, 4f, 0f, false, false, 45f, 42.69f)
                lineTo(58.23f, 57.2f)
                arcTo(83.38f, 83.38f, 0f, false, false, 44f, 104f)
                curveToRelative(0f, 31.79f, 11.28f, 42.68f, 21.24f, 52.28f)
                curveTo(73.16f, 163.91f, 80f, 170.51f, 80f, 188f)
                arcToRelative(48.05f, 48.05f, 0f, false, false, 48f, 48f)
                curveToRelative(13.71f, 0f, 25.52f, -5.87f, 35.08f, -17.45f)
                arcToRelative(4f, 4f, 0f, false, false, -6.16f, -5.1f)
                curveTo(148.83f, 223.24f, 139.37f, 228f, 128f, 228f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, -40f)
                curveToRelative(0f, -20.89f, -8.75f, -29.33f, -17.21f, -37.48f)
                curveTo(61.55f, 141.61f, 52f, 132.4f, 52f, 104f)
                arcTo(75.36f, 75.36f, 0f, false, true, 63.8f, 63.33f)
                lineToRelative(23f, 25.27f)
                arcTo(43.73f, 43.73f, 0f, false, false, 84f, 104f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcToRelative(36.2f, 36.2f, 0f, false, true, 1f, -8.53f)
                lineTo(141.65f, 149f)
                arcTo(37f, 37f, 0f, false, false, 140f, 160f)
                arcToRelative(20f, 20f, 0f, false, false, 28.24f, 18.21f)
                lineTo(205f, 218.69f)
                arcToRelative(4f, 4f, 0f, true, false, 5.92f, -5.38f)
                close()
                moveTo(160f, 172f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                arcToRelative(29.55f, 29.55f, 0f, false, true, 0.24f, -3.79f)
                lineToRelative(14.13f, 15.55f)
                arcTo(12.37f, 12.37f, 0f, false, true, 160f, 172f)
                close()
                moveTo(83.55f, 37.36f)
                arcToRelative(4f, 4f, 0f, false, true, 1.37f, -5.49f)
                arcTo(84f, 84f, 0f, false, true, 212f, 104f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                arcTo(76f, 76f, 0f, false, false, 89f, 38.74f)
                arcTo(4f, 4f, 0f, false, true, 83.55f, 37.36f)
                close()
                moveToRelative(76.89f, 80.81f)
                arcTo(29.85f, 29.85f, 0f, false, false, 164f, 104f)
                arcToRelative(36f, 36f, 0f, false, false, -47.68f, -34.06f)
                arcToRelative(4f, 4f, 0f, true, true, -2.59f, -7.57f)
                arcTo(44f, 44f, 0f, false, true, 172f, 104f)
                arcToRelative(38f, 38f, 0f, false, true, -4.46f, 17.84f)
                arcTo(4f, 4f, 0f, false, true, 164f, 124f)
                arcToRelative(3.87f, 3.87f, 0f, false, true, -1.83f, -0.45f)
                arcTo(4f, 4f, 0f, false, true, 160.44f, 118.17f)
                close()
            }
        }.build()
        return _EarSlash!!
    }

@Suppress("ObjectPropertyName")
private var _EarSlash: ImageVector? = null
