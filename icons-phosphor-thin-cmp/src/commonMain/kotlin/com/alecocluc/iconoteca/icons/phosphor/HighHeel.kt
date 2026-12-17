package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HighHeel: ImageVector
    get() {
        if (_HighHeel != null) {
            return _HighHeel!!
        }
        _HighHeel = ImageVector.Builder(
            name = "HighHeel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.09f, 168.09f)
                lineTo(178f, 156.35f)
                lineTo(66.83f, 45.17f)
                arcTo(4f, 4f, 0f, false, false, 63.91f, 44f)
                arcToRelative(4f, 4f, 0f, false, false, -2.86f, 1.3f)
                curveTo(39.74f, 68.6f, 28f, 98f, 28f, 128f)
                verticalLineToRelative(72f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(144.36f)
                arcToRelative(116.73f, 116.73f, 0f, false, true, 55.59f, 60.23f)
                arcTo(11.93f, 11.93f, 0f, false, false, 150.72f, 212f)
                horizontalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineToRelative(-4.73f)
                arcTo(27.74f, 27.74f, 0f, false, false, 230.09f, 168.09f)
                close()
                moveTo(76f, 200f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(132.08f)
                arcToRelative(114.9f, 114.9f, 0f, false, true, 40f, 8.62f)
                close()
                moveToRelative(168f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(150.72f)
                arcToRelative(4f, 4f, 0f, false, true, -3.71f, -2.42f)
                arcToRelative(124.36f, 124.36f, 0f, false, false, -44.87f, -55.76f)
                arcToRelative(123.1f, 123.1f, 0f, false, false, -66.07f, -21.75f)
                curveToRelative(0.93f, -25.33f, 10.8f, -50f, 28.11f, -70.23f)
                lineToRelative(109f, 109f)
                arcToRelative(4f, 4f, 0f, false, false, 2f, 1.07f)
                lineToRelative(53.22f, 12f)
                arcTo(19.79f, 19.79f, 0f, false, true, 244f, 195.31f)
                close()
            }
        }.build()
        return _HighHeel!!
    }

@Suppress("ObjectPropertyName")
private var _HighHeel: ImageVector? = null
