package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AppleLogo: ImageVector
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
                moveTo(227f, 168f)
                arcToRelative(12f, 12f, 0f, false, false, -4.21f, -5.09f)
                curveTo(207.25f, 152.22f, 204f, 133.68f, 204f, 120f)
                curveToRelative(0f, -16.17f, 12.68f, -30.6f, 20.25f, -37.76f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -17.43f)
                curveTo(210.89f, 52.17f, 188.81f, 44f, 168f, 44f)
                arcToRelative(76.29f, 76.29f, 0f, false, false, -40f, 11.37f)
                arcToRelative(75.59f, 75.59f, 0f, false, false, -93.58f, 11f)
                arcTo(78.64f, 78.64f, 0f, false, false, 12f, 123.51f)
                arcTo(131f, 131f, 0f, false, false, 53.43f, 216f)
                arcTo(43.81f, 43.81f, 0f, false, false, 83.6f, 228f)
                horizontalLineToRelative(87.69f)
                arcToRelative(43.87f, 43.87f, 0f, false, false, 32.05f, -13.85f)
                arcToRelative(127.63f, 127.63f, 0f, false, false, 18.4f, -25.39f)
                curveToRelative(1.57f, -2.88f, 3f, -5.71f, 4.14f, -8.41f)
                curveTo(227.47f, 176.67f, 229.12f, 172.87f, 227f, 168f)
                close()
                moveToRelative(-41.23f, 29.82f)
                arcTo(19.78f, 19.78f, 0f, false, true, 171.29f, 204f)
                horizontalLineTo(83.6f)
                arcToRelative(19.85f, 19.85f, 0f, false, true, -13.7f, -5.42f)
                arcTo(107.18f, 107.18f, 0f, false, true, 36f, 122.88f)
                arcTo(54.49f, 54.49f, 0f, false, true, 51.5f, 83.28f)
                arcTo(50.86f, 50.86f, 0f, false, true, 88f, 68f)
                horizontalLineToRelative(0.72f)
                arcTo(51.5f, 51.5f, 0f, false, true, 120.48f, 79.4f)
                arcToRelative(12f, 12f, 0f, false, false, 15f, 0f)
                arcTo(51.41f, 51.41f, 0f, false, true, 168f, 68f)
                arcToRelative(67.24f, 67.24f, 0f, false, true, 29.88f, 7.4f)
                curveTo(186.26f, 89.66f, 180f, 105.13f, 180f, 120f)
                curveToRelative(0f, 23.33f, 7.47f, 42.89f, 21.25f, 56.19f)
                arcTo(103.3f, 103.3f, 0f, false, true, 185.76f, 197.81f)
                close()
                moveTo(128.75f, 13f)
                arcTo(43.83f, 43.83f, 0f, false, true, 142.17f, 1.51f)
                arcToRelative(12f, 12f, 0f, false, true, 11.64f, 21f)
                arcToRelative(19.84f, 19.84f, 0f, false, false, -6.11f, 5.24f)
                arcTo(12f, 12f, 0f, false, true, 128.75f, 13f)
                close()
            }
        }.build()
        return _AppleLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AppleLogo: ImageVector? = null
