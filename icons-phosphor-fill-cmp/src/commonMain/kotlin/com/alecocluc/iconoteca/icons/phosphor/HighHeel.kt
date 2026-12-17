package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.HighHeel: ImageVector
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
                moveTo(88f, 172.18f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(156f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(4f)
                arcToRelative(95.27f, 95.27f, 0f, false, true, 54.26f, 16.88f)
                lineToRelative(0f, 0f)
                arcTo(3.93f, 3.93f, 0f, false, true, 88f, 172.18f)
                close()
                moveToRelative(143f, -8f)
                lineTo(180f, 152.7f)
                lineTo(69.66f, 42.34f)
                arcToRelative(8f, 8f, 0f, false, false, -8.45f, -1.85f)
                arcTo(8.37f, 8.37f, 0f, false, false, 58f, 42.73f)
                curveTo(36.06f, 66.75f, 24f, 97f, 24f, 128f)
                verticalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(4f)
                arcToRelative(111.06f, 111.06f, 0f, false, true, 56f, 15.06f)
                lineToRelative(0f, 0f)
                curveToRelative(2.48f, 1.45f, 4.91f, 3f, 7.3f, 4.62f)
                arcToRelative(112.45f, 112.45f, 0f, false, true, 40.55f, 50.39f)
                arcTo(15.9f, 15.9f, 0f, false, false, 150.72f, 216f)
                horizontalLineTo(240f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineToRelative(-4.73f)
                arcTo(31.72f, 31.72f, 0f, false, false, 231f, 164.19f)
                close()
            }
        }.build()
        return _HighHeel!!
    }

@Suppress("ObjectPropertyName")
private var _HighHeel: ImageVector? = null
