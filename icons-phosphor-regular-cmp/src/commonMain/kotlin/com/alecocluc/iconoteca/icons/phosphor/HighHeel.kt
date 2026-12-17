package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.HighHeel: ImageVector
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
                moveTo(231f, 164.19f)
                lineTo(180f, 152.7f)
                lineTo(69.66f, 42.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.56f, 0.26f)
                curveTo(36.11f, 66.64f, 24f, 97f, 24f, 128f)
                verticalLineToRelative(72f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(72f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(151.06f)
                curveToRelative(2.49f, 1.45f, 4.94f, 3f, 7.34f, 4.64f)
                arcToRelative(112.45f, 112.45f, 0f, false, true, 40.55f, 50.39f)
                arcTo(15.9f, 15.9f, 0f, false, false, 150.72f, 216f)
                horizontalLineTo(240f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineToRelative(-4.73f)
                arcTo(31.72f, 31.72f, 0f, false, false, 231f, 164.19f)
                close()
                moveTo(72f, 200f)
                horizontalLineTo(40f)
                verticalLineTo(136.29f)
                arcToRelative(110.88f, 110.88f, 0f, false, true, 32f, 7.12f)
                close()
                moveToRelative(168f, 0f)
                horizontalLineTo(150.68f)
                arcToRelative(128.36f, 128.36f, 0f, false, false, -46.27f, -57.46f)
                arcToRelative(126.9f, 126.9f, 0f, false, false, -64.12f, -22.26f)
                arcTo(110.67f, 110.67f, 0f, false, true, 64.46f, 59.78f)
                lineTo(170.34f, 165.66f)
                arcToRelative(8f, 8f, 0f, false, false, 3.9f, 2.14f)
                lineToRelative(53.24f, 12f)
                arcTo(15.81f, 15.81f, 0f, false, true, 240f, 195.31f)
                close()
            }
        }.build()
        return _HighHeel!!
    }

@Suppress("ObjectPropertyName")
private var _HighHeel: ImageVector? = null
