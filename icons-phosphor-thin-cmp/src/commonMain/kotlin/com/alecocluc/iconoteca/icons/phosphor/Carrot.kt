package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Carrot: ImageVector
    get() {
        if (_Carrot != null) {
            return _Carrot!!
        }
        _Carrot = ImageVector.Builder(
            name = "Carrot",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 68f)
                horizontalLineTo(193.66f)
                lineToRelative(33.17f, -33.17f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                lineTo(188f, 62.34f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(64f)
                arcToRelative(60f, 60f, 0f, false, false, -78.39f, 5.54f)
                lineToRelative(0f, 0f)
                horizontalLineToRelative(0f)
                curveToRelative(-17.12f, 16.79f, -34.51f, 45.72f, -51.7f, 86f)
                curveToRelative(-11.93f, 28f, -19.61f, 52f, -20.59f, 55.09f)
                arcTo(12.05f, 12.05f, 0f, false, false, 40f, 228f)
                arcToRelative(12f, 12f, 0f, false, false, 5.36f, -1.28f)
                curveToRelative(3.12f, -1f, 27.13f, -8.65f, 55.09f, -20.59f)
                curveToRelative(40.29f, -17.2f, 69.24f, -34.61f, 86f, -51.71f)
                arcTo(60f, 60f, 0f, false, false, 192f, 76f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-51.26f, 80.79f)
                curveToRelative(-9.76f, 10f, -23.42f, 19.39f, -38.37f, 27.91f)
                lineToRelative(-27.54f, -27.53f)
                arcToRelative(4f, 4f, 0f, false, false, -5.65f, 5.65f)
                lineToRelative(25.9f, 25.91f)
                curveTo(92.61f, 203.55f, 43.34f, 219f, 42.64f, 219.18f)
                arcToRelative(4.45f, 4.45f, 0f, false, false, -0.71f, 0.3f)
                arcToRelative(4f, 4f, 0f, false, true, -5.41f, -5.41f)
                arcToRelative(4.45f, 4.45f, 0f, false, false, 0.3f, -0.71f)
                curveToRelative(0.29f, -1f, 29.72f, -95f, 67.62f, -135.27f)
                lineToRelative(36.74f, 36.73f)
                arcToRelative(4f, 4f, 0f, false, false, 5.65f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -5.65f)
                lineTo(110.18f, 72.52f)
                arcToRelative(52f, 52f, 0f, false, true, 70.56f, 76.27f)
                close()
            }
        }.build()
        return _Carrot!!
    }

@Suppress("ObjectPropertyName")
private var _Carrot: ImageVector? = null
