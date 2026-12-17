package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Hammer: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(245.66f, 129f)
                lineTo(217f, 157.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.3f, 0f)
                lineTo(168.1f, 120f)
                lineToRelative(-28f, 28f)
                lineToRelative(-32f, -32f)
                lineToRelative(28f, -28f)
                lineTo(80f, 31.78f)
                arcToRelative(87.81f, 87.81f, 0f, false, true, 98.31f, 18f)
                lineToRelative(67.35f, 67.89f)
                arcTo(8f, 8f, 0f, false, true, 245.66f, 129f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251.34f, 112f)
                lineTo(183.88f, 44.08f)
                arcToRelative(96.1f, 96.1f, 0f, false, false, -135.77f, 0f)
                lineToRelative(-0.09f, 0.09f)
                lineTo(34.25f, 58.4f)
                arcTo(8f, 8f, 0f, false, false, 45.74f, 69.53f)
                lineTo(59.47f, 55.35f)
                arcToRelative(79.92f, 79.92f, 0f, false, true, 18.71f, -13.9f)
                lineTo(124.68f, 88f)
                lineToRelative(-96f, 96f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 22.63f)
                lineToRelative(20.69f, 20.69f)
                arcToRelative(16f, 16f, 0f, false, false, 22.63f, 0f)
                lineToRelative(96f, -96f)
                lineToRelative(14.34f, 14.34f)
                horizontalLineToRelative(0f)
                lineTo(200f, 163.3f)
                arcToRelative(16f, 16f, 0f, false, false, 22.63f, 0f)
                lineToRelative(28.69f, -28.69f)
                arcTo(16f, 16f, 0f, false, false, 251.34f, 112f)
                close()
                moveTo(60.68f, 216f)
                lineTo(40f, 195.31f)
                lineToRelative(68f, -68f)
                lineTo(128.68f, 148f)
                close()
                moveTo(162.34f, 114.32f)
                lineTo(140f, 136.67f)
                lineTo(119.31f, 116f)
                lineToRelative(22.35f, -22.35f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -11.32f)
                lineTo(94.32f, 35f)
                arcToRelative(80f, 80f, 0f, false, true, 78.23f, 20.41f)
                lineToRelative(44.22f, 44.51f)
                lineTo(188f, 128.66f)
                lineToRelative(-14.34f, -14.34f)
                arcTo(8f, 8f, 0f, false, false, 162.34f, 114.32f)
                close()
                moveToRelative(49f, 37.66f)
                lineToRelative(-12f, -12f)
                lineTo(228f, 111.25f)
                lineToRelative(12f, 12f)
                close()
            }
        }.build()
        return _Hammer!!
    }

@Suppress("ObjectPropertyName")
private var _Hammer: ImageVector? = null
