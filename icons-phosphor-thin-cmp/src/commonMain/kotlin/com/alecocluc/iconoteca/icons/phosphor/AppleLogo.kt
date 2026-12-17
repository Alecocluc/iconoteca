package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.AppleLogo: ImageVector
    get() {
        if (_AppleLogo != null) {
            return _AppleLogo!!
        }
        _AppleLogo = ImageVector.Builder(
            name = "AppleLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(218.27f, 169.49f)
                curveTo(199.86f, 156.84f, 196f, 135.6f, 196f, 120f)
                curveToRelative(0f, -19.17f, 14.25f, -35.53f, 22.75f, -43.57f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -5.81f)
                curveTo(207f, 59.48f, 186.59f, 52f, 168f, 52f)
                arcToRelative(68.3f, 68.3f, 0f, false, false, -40f, 13f)
                arcToRelative(67.61f, 67.61f, 0f, false, false, -87.88f, 7f)
                arcTo(70.65f, 70.65f, 0f, false, false, 20f, 123.3f)
                arcToRelative(123.11f, 123.11f, 0f, false, false, 38.9f, 86.92f)
                arcTo(35.81f, 35.81f, 0f, false, false, 83.6f, 220f)
                horizontalLineToRelative(87.7f)
                arcToRelative(35.84f, 35.84f, 0f, false, false, 26.19f, -11.3f)
                arcToRelative(119.93f, 119.93f, 0f, false, false, 17.24f, -23.79f)
                curveToRelative(6.08f, -11.1f, 5.42f, -12.62f, 4.94f, -13.72f)
                arcTo(4f, 4f, 0f, false, false, 218.27f, 169.49f)
                close()
                moveToRelative(-26.64f, 33.77f)
                arcTo(27.83f, 27.83f, 0f, false, true, 171.3f, 212f)
                horizontalLineTo(83.6f)
                arcToRelative(27.84f, 27.84f, 0f, false, true, -19.19f, -7.6f)
                arcTo(115.15f, 115.15f, 0f, false, true, 28f, 123.09f)
                arcTo(62.55f, 62.55f, 0f, false, true, 45.81f, 77.66f)
                arcTo(58.78f, 58.78f, 0f, false, true, 88f, 60f)
                horizontalLineToRelative(0.84f)
                arcToRelative(59.37f, 59.37f, 0f, false, true, 36.66f, 13.15f)
                arcToRelative(4f, 4f, 0f, false, false, 5f, 0f)
                arcTo(59.35f, 59.35f, 0f, false, true, 168f, 60f)
                curveToRelative(15.12f, 0f, 31.45f, 5.41f, 42.11f, 13.73f)
                curveTo(200.68f, 83.42f, 188f, 100.16f, 188f, 120f)
                curveToRelative(0f, 23.79f, 8f, 42.44f, 23.12f, 54.17f)
                arcTo(107.64f, 107.64f, 0f, false, true, 191.63f, 203.26f)
                close()
                moveTo(132.13f, 31f)
                arcTo(36f, 36f, 0f, false, true, 167f, 4f)
                horizontalLineToRelative(1f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineToRelative(-1f)
                arcToRelative(28f, 28f, 0f, false, false, -27.12f, 21f)
                arcTo(4f, 4f, 0f, false, true, 136f, 36f)
                arcToRelative(3.87f, 3.87f, 0f, false, true, -1f, -0.13f)
                arcTo(4f, 4f, 0f, false, true, 132.13f, 31f)
                close()
            }
        }.build()
        return _AppleLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AppleLogo: ImageVector? = null
