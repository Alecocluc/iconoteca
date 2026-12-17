package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Recycle: ImageVector
    get() {
        if (_Recycle != null) {
            return _Recycle!!
        }
        _Recycle = ImageVector.Builder(
            name = "Recycle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 208f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -13.84f, -24f)
                lineToRelative(88f, -152f)
                arcToRelative(16f, 16f, 0f, false, true, 27.7f, 0f)
                lineToRelative(88f, 152f)
                arcTo(16f, 16f, 0f, false, true, 216f, 208f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(24f, 24f, 0f, false, true, -20.77f, -36f)
                lineToRelative(34.29f, -59.25f)
                lineTo(39.47f, 124.5f)
                arcTo(8f, 8f, 0f, true, true, 35.33f, 109f)
                lineToRelative(32.77f, -8.77f)
                arcToRelative(8f, 8f, 0f, false, true, 9.8f, 5.66f)
                lineToRelative(8.79f, 32.77f)
                arcTo(8f, 8f, 0f, false, true, 81f, 148.5f)
                arcToRelative(8.37f, 8.37f, 0f, false, true, -2.08f, 0.27f)
                arcToRelative(8f, 8f, 0f, false, true, -7.72f, -5.93f)
                lineToRelative(-3.8f, -14.15f)
                lineTo(33.11f, 188f)
                arcTo(8f, 8f, 0f, false, false, 40f, 200f)
                horizontalLineTo(88f)
                arcTo(8f, 8f, 0f, false, true, 96f, 208f)
                close()
                moveToRelative(140.73f, -28f)
                lineToRelative(-23.14f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, -13.84f, 8f)
                lineToRelative(23.14f, 40f)
                arcTo(8f, 8f, 0f, false, true, 216f, 200f)
                horizontalLineTo(147.31f)
                lineToRelative(10.34f, -10.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.31f, -11.32f)
                lineToRelative(-24f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(24f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, 11.31f, -11.32f)
                lineTo(147.31f, 216f)
                horizontalLineTo(216f)
                arcToRelative(24f, 24f, 0f, false, false, 20.77f, -36f)
                close()
                moveTo(128f, 32f)
                arcToRelative(7.85f, 7.85f, 0f, false, true, 6.92f, 4f)
                lineToRelative(34.29f, 59.25f)
                lineToRelative(-14.08f, -3.78f)
                arcTo(8f, 8f, 0f, false, false, 151f, 106.92f)
                lineToRelative(32.78f, 8.79f)
                arcToRelative(8.23f, 8.23f, 0f, false, false, 2.07f, 0.27f)
                arcToRelative(8f, 8f, 0f, false, false, 7.72f, -5.93f)
                lineToRelative(8.79f, -32.79f)
                arcToRelative(8f, 8f, 0f, true, false, -15.45f, -4.14f)
                lineToRelative(-3.8f, 14.17f)
                lineTo(148.77f, 28f)
                arcToRelative(24f, 24f, 0f, false, false, -41.54f, 0f)
                lineTo(84.07f, 68f)
                arcToRelative(8f, 8f, 0f, false, false, 13.85f, 8f)
                lineToRelative(23.16f, -40f)
                arcTo(7.85f, 7.85f, 0f, false, true, 128f, 32f)
                close()
            }
        }.build()
        return _Recycle!!
    }

@Suppress("ObjectPropertyName")
private var _Recycle: ImageVector? = null
