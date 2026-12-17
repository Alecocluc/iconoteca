package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Hammer: ImageVector
    get() {
        if (_Hammer != null) {
            return _Hammer!!
        }
        _Hammer = ImageVector.Builder(
            name = "Hammer",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248.5f, 114.81f)
                lineTo(181.05f, 46.9f)
                arcTo(92.1f, 92.1f, 0f, false, false, 50.9f, 47f)
                lineTo(37.12f, 61.18f)
                arcToRelative(4f, 4f, 0f, true, false, 5.75f, 5.56f)
                lineTo(56.6f, 52.56f)
                arcToRelative(83.75f, 83.75f, 0f, false, true, 22.34f, -16f)
                lineTo(130.34f, 88f)
                lineTo(31.51f, 186.82f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineTo(52.2f, 224.48f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineTo(168f, 125.63f)
                lineToRelative(17.17f, 17.18f)
                horizontalLineToRelative(0f)
                lineToRelative(17.66f, 17.66f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(28.69f, -28.69f)
                arcTo(12f, 12f, 0f, false, false, 248.5f, 114.81f)
                close()
                moveToRelative(-185f, 104f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineTo(37.17f, 198.14f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineTo(108f, 121.63f)
                lineTo(134.34f, 148f)
                close()
                moveTo(165.17f, 117.15f)
                lineTo(140f, 142.32f)
                lineTo(113.65f, 116f)
                lineTo(138.83f, 90.8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -5.66f)
                lineToRelative(-52f, -52f)
                arcToRelative(84.11f, 84.11f, 0f, false, true, 88.52f, 19.38f)
                lineToRelative(47f, 47.35f)
                lineTo(188f, 134.32f)
                lineToRelative(-17.17f, -17.17f)
                arcTo(4f, 4f, 0f, false, false, 165.17f, 117.15f)
                close()
                moveToRelative(77.66f, 9f)
                lineToRelative(-28.68f, 28.69f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineTo(193.66f, 140f)
                lineToRelative(34.39f, -34.4f)
                lineToRelative(14.78f, 14.88f)
                arcTo(4f, 4f, 0f, false, true, 242.83f, 126.12f)
                close()
            }
        }.build()
        return _Hammer!!
    }

@Suppress("ObjectPropertyName")
private var _Hammer: ImageVector? = null
