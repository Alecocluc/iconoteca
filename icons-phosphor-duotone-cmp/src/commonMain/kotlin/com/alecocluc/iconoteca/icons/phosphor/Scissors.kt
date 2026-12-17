package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Scissors: ImageVector
    get() {
        if (_Scissors != null) {
            return _Scissors!!
        }
        _Scissors = ImageVector.Builder(
            name = "Scissors",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(40.2f, 95.8f)
                arcToRelative(28f, 28f, 0f, true, true, 39.6f, 0f)
                arcTo(28f, 28f, 0f, false, true, 40.2f, 95.8f)
                close()
                moveToRelative(0f, 64.4f)
                arcToRelative(28f, 28f, 0f, true, false, 39.6f, 0f)
                arcTo(28f, 28f, 0f, false, false, 40.2f, 160.2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(157.73f, 113.13f)
                arcTo(8f, 8f, 0f, false, true, 159.82f, 102f)
                lineTo(227.48f, 55.7f)
                arcToRelative(8f, 8f, 0f, false, true, 9f, 13.21f)
                lineToRelative(-67.67f, 46.3f)
                arcToRelative(7.92f, 7.92f, 0f, false, true, -4.51f, 1.4f)
                arcTo(8f, 8f, 0f, false, true, 157.73f, 113.13f)
                close()
                moveToRelative(80.87f, 85.09f)
                arcToRelative(8f, 8f, 0f, false, true, -11.12f, 2.08f)
                lineTo(136f, 137.7f)
                lineTo(93.49f, 166.78f)
                arcToRelative(36f, 36f, 0f, true, true, -9f, -13.19f)
                lineTo(121.83f, 128f)
                lineTo(84.44f, 102.41f)
                arcToRelative(35.86f, 35.86f, 0f, true, true, 9f, -13.19f)
                lineToRelative(143f, 97.87f)
                arcTo(8f, 8f, 0f, false, true, 238.6f, 198.22f)
                close()
                moveTo(80f, 180f)
                arcToRelative(20f, 20f, 0f, true, false, -5.86f, 14.14f)
                arcTo(19.85f, 19.85f, 0f, false, false, 80f, 180f)
                close()
                moveTo(74.14f, 90.13f)
                arcToRelative(20f, 20f, 0f, true, false, -28.28f, 0f)
                arcTo(19.85f, 19.85f, 0f, false, false, 74.14f, 90.13f)
                close()
            }
        }.build()
        return _Scissors!!
    }

@Suppress("ObjectPropertyName")
private var _Scissors: ImageVector? = null
