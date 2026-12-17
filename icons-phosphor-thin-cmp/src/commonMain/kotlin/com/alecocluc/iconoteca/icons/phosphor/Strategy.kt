package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Strategy: ImageVector
    get() {
        if (_Strategy != null) {
            return _Strategy!!
        }
        _Strategy = ImageVector.Builder(
            name = "Strategy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(68f, 156f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 68f, 156f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 68f, 212f)
                close()
                moveTo(37.17f, 109.17f)
                lineTo(54.34f, 92f)
                lineTo(37.17f, 74.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(60f, 86.34f)
                lineTo(77.17f, 69.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineTo(65.66f, 92f)
                lineToRelative(17.17f, 17.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(60f, 97.66f)
                lineTo(42.83f, 114.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                close()
                moveToRelative(181.66f, 96f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(196f, 193.66f)
                lineToRelative(-17.17f, 17.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(190.34f, 188f)
                lineToRelative(-17.17f, -17.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(196f, 182.34f)
                lineToRelative(17.17f, -17.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineTo(201.66f, 188f)
                close()
                moveToRelative(-46.21f, -93.41f)
                curveToRelative(-5.82f, 21f, -23.77f, 39.15f, -43.65f, 44.12f)
                arcToRelative(4.09f, 4.09f, 0f, false, true, -1f, 0.12f)
                arcToRelative(4f, 4f, 0f, false, true, -1f, -7.88f)
                curveToRelative(16.94f, -4.24f, 32.87f, -20.42f, 37.88f, -38.49f)
                curveToRelative(3.47f, -12.53f, 3.55f, -31.51f, -15.74f, -50.8f)
                lineTo(140f, 49.66f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(145.66f)
                lineToRelative(9.17f, 9.17f)
                curveTo(172f, 70.35f, 178.33f, 91.16f, 172.62f, 111.76f)
                close()
            }
        }.build()
        return _Strategy!!
    }

@Suppress("ObjectPropertyName")
private var _Strategy: ImageVector? = null
