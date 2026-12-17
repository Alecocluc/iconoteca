package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Hammer: ImageVector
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
                moveTo(249.92f, 113.4f)
                lineTo(182.47f, 45.49f)
                arcToRelative(94.12f, 94.12f, 0f, false, false, -133f, 0.06f)
                lineTo(35.68f, 59.78f)
                arcToRelative(6f, 6f, 0f, false, false, 8.63f, 8.35f)
                lineTo(58f, 54f)
                arcTo(82f, 82f, 0f, false, true, 78.55f, 39f)
                lineToRelative(49f, 49f)
                lineTo(30.09f, 185.4f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, 19.81f)
                lineTo(50.78f, 225.9f)
                arcToRelative(14f, 14f, 0f, false, false, 19.8f, 0f)
                lineTo(168f, 128.46f)
                lineToRelative(33.42f, 33.42f)
                arcToRelative(14f, 14f, 0f, false, false, 19.8f, 0f)
                lineToRelative(28.68f, -28.69f)
                arcTo(14f, 14f, 0f, false, false, 249.92f, 113.4f)
                close()
                moveTo(62.1f, 217.41f)
                arcToRelative(2f, 2f, 0f, false, true, -2.83f, 0f)
                lineTo(38.58f, 196.72f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                lineTo(108f, 124.46f)
                lineTo(131.51f, 148f)
                close()
                moveTo(163.76f, 115.73f)
                lineTo(140f, 139.49f)
                lineTo(116.48f, 116f)
                lineToRelative(23.76f, -23.76f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -8.49f)
                lineTo(90.54f, 34f)
                arcTo(82.07f, 82.07f, 0f, false, true, 174f, 54f)
                lineToRelative(45.62f, 45.93f)
                lineTo(188f, 131.49f)
                lineToRelative(-15.76f, -15.76f)
                arcTo(6f, 6f, 0f, false, false, 163.76f, 115.73f)
                close()
                moveToRelative(77.66f, 9f)
                lineToRelative(-28.69f, 28.7f)
                arcToRelative(2f, 2f, 0f, false, true, -2.83f, 0f)
                lineTo(196.49f, 140f)
                lineToRelative(31.56f, -31.57f)
                lineToRelative(13.37f, 13.46f)
                arcTo(2f, 2f, 0f, false, true, 241.42f, 124.7f)
                close()
            }
        }.build()
        return _Hammer!!
    }

@Suppress("ObjectPropertyName")
private var _Hammer: ImageVector? = null
