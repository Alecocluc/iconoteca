package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TreePalm: ImageVector
    get() {
        if (_TreePalm != null) {
            return _TreePalm!!
        }
        _TreePalm = ImageVector.Builder(
            name = "TreePalm",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.35f, 54.61f)
                arcToRelative(64.87f, 64.87f, 0f, false, false, -94.85f, 0f)
                arcTo(70f, 70f, 0f, false, false, 128f, 75f)
                arcToRelative(70f, 70f, 0f, false, false, -13.5f, -20.37f)
                arcToRelative(64.87f, 64.87f, 0f, false, false, -94.85f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 2f, 9.64f)
                lineToRelative(61.83f, 26.9f)
                curveToRelative(-1.85f, 0.34f, -3.7f, 0.74f, -5.54f, 1.23f)
                arcToRelative(69.42f, 69.42f, 0f, false, false, -42.5f, 32.39f)
                arcToRelative(68.65f, 68.65f, 0f, false, false, -7f, 52.79f)
                arcToRelative(6f, 6f, 0f, false, false, 3.86f, 4.12f)
                arcToRelative(6.1f, 6.1f, 0f, false, false, 1.93f, 0.32f)
                arcToRelative(6f, 6f, 0f, false, false, 3.64f, -1.23f)
                lineTo(122f, 116.64f)
                verticalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(116.64f)
                lineToRelative(84.17f, 64.13f)
                arcToRelative(6f, 6f, 0f, false, false, 3.64f, 1.23f)
                arcToRelative(6.1f, 6.1f, 0f, false, false, 1.93f, -0.32f)
                arcToRelative(6f, 6f, 0f, false, false, 3.86f, -4.12f)
                arcToRelative(68.65f, 68.65f, 0f, false, false, -7f, -52.79f)
                arcToRelative(69.42f, 69.42f, 0f, false, false, -42.5f, -32.39f)
                curveToRelative(-1.84f, -0.49f, -3.69f, -0.89f, -5.54f, -1.23f)
                lineToRelative(61.83f, -26.9f)
                arcToRelative(6f, 6f, 0f, false, false, 2f, -9.64f)
                close()
                moveTo(67.08f, 46f)
                arcToRelative(53.16f, 53.16f, 0f, false, true, 38.73f, 16.88f)
                arcToRelative(58.77f, 58.77f, 0f, false, true, 15.47f, 31.65f)
                lineTo(34.93f, 57f)
                arcTo(52.59f, 52.59f, 0f, false, true, 67.08f, 46f)
                close()
                moveTo(38.29f, 165.33f)
                arcToRelative(56.77f, 56.77f, 0f, false, true, 7.48f, -34.53f)
                arcTo(57.58f, 57.58f, 0f, false, true, 81f, 104f)
                arcToRelative(58.79f, 58.79f, 0f, false, true, 15.12f, -2f)
                arcToRelative(57.67f, 57.67f, 0f, false, true, 20.43f, 3.73f)
                close()
                moveTo(210.23f, 130.8f)
                arcToRelative(56.77f, 56.77f, 0f, false, true, 7.48f, 34.53f)
                lineToRelative(-78.24f, -59.61f)
                arcToRelative(58.24f, 58.24f, 0f, false, true, 70.76f, 25.08f)
                close()
                moveTo(134.72f, 94.53f)
                arcToRelative(58.77f, 58.77f, 0f, false, true, 15.47f, -31.65f)
                arcTo(53.16f, 53.16f, 0f, false, true, 188.92f, 46f)
                arcToRelative(52.59f, 52.59f, 0f, false, true, 32.15f, 11f)
                close()
            }
        }.build()
        return _TreePalm!!
    }

@Suppress("ObjectPropertyName")
private var _TreePalm: ImageVector? = null
