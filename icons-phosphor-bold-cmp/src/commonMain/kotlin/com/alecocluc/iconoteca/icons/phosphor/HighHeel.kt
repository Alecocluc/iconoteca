package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HighHeel: ImageVector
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
                moveTo(227.93f, 160.31f)
                lineToRelative(-45.82f, -11.17f)
                lineTo(72.49f, 39.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17.34f, 0.39f)
                curveTo(32.48f, 64.68f, 20f, 96f, 20f, 128f)
                verticalLineToRelative(72f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(72f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(158.29f)
                lineToRelative(1.07f, 0.71f)
                arcToRelative(108.44f, 108.44f, 0f, false, true, 39.11f, 48.6f)
                arcTo(19.9f, 19.9f, 0f, false, false, 150.72f, 220f)
                horizontalLineTo(236f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineToRelative(-4.73f)
                arcTo(35.68f, 35.68f, 0f, false, false, 227.93f, 160.31f)
                close()
                moveTo(68f, 196f)
                horizontalLineTo(44f)
                verticalLineTo(140.67f)
                arcToRelative(106.69f, 106.69f, 0f, false, true, 24f, 5.51f)
                close()
                moveToRelative(164f, 0f)
                horizontalLineTo(153.35f)
                arcToRelative(132.44f, 132.44f, 0f, false, false, -46.67f, -56.77f)
                arcToRelative(131.08f, 131.08f, 0f, false, false, -62f, -22.63f)
                arcTo(106.69f, 106.69f, 0f, false, true, 64.87f, 65.84f)
                lineTo(167.51f, 168.49f)
                arcToRelative(12.06f, 12.06f, 0f, false, false, 5.65f, 3.17f)
                lineToRelative(49.2f, 12f)
                lineToRelative(0.25f, 0.06f)
                arcToRelative(11.84f, 11.84f, 0f, false, true, 9.39f, 11.6f)
                close()
            }
        }.build()
        return _HighHeel!!
    }

@Suppress("ObjectPropertyName")
private var _HighHeel: ImageVector? = null
