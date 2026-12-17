package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FileXls: ImageVector
    get() {
        if (_FileXls != null) {
            return _FileXls!!
        }
        _FileXls = ImageVector.Builder(
            name = "FileXls",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48f, 120f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -2.34f, -5.66f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineToRelative(72f)
                arcTo(8f, 8f, 0f, false, false, 48f, 120f)
                close()
                moveTo(152f, 44f)
                lineToRelative(44f, 44f)
                horizontalLineTo(152f)
                close()
                moveToRelative(4f, 164f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(48f)
                horizontalLineToRelative(20f)
                arcTo(8f, 8f, 0f, false, true, 156f, 208f)
                close()
                moveTo(94.51f, 156.65f)
                lineTo(77.83f, 180f)
                lineToRelative(16.68f, 23.35f)
                arcToRelative(8f, 8f, 0f, false, true, -13f, 9.3f)
                lineTo(68f, 193.76f)
                lineTo(54.51f, 212.65f)
                arcToRelative(8f, 8f, 0f, true, true, -13f, -9.3f)
                lineTo(58.17f, 180f)
                lineTo(41.49f, 156.65f)
                arcToRelative(8f, 8f, 0f, true, true, 13f, -9.3f)
                lineTo(68f, 166.24f)
                lineToRelative(13.49f, -18.89f)
                arcToRelative(8f, 8f, 0f, false, true, 13f, 9.3f)
                close()
                moveToRelative(121.28f, 39.66f)
                arcToRelative(20.81f, 20.81f, 0f, false, true, -9.18f, 15.23f)
                curveTo(201.42f, 215f, 194.94f, 216f, 189.12f, 216f)
                arcToRelative(60.63f, 60.63f, 0f, false, true, -15.19f, -2f)
                arcToRelative(8f, 8f, 0f, false, true, 4.31f, -15.41f)
                curveToRelative(4.38f, 1.21f, 14.94f, 2.71f, 19.54f, -0.35f)
                curveToRelative(0.89f, -0.6f, 1.84f, -1.52f, 2.15f, -3.93f)
                curveToRelative(0.34f, -2.67f, -0.72f, -4.1f, -12.78f, -7.59f)
                curveToRelative(-9.35f, -2.7f, -25f, -7.23f, -23f, -23.12f)
                arcToRelative(20.58f, 20.58f, 0f, false, true, 8.95f, -14.94f)
                curveToRelative(11.84f, -8f, 30.72f, -3.31f, 32.83f, -2.76f)
                arcToRelative(8f, 8f, 0f, false, true, -4.07f, 15.48f)
                curveToRelative(-4.48f, -1.17f, -15.22f, -2.56f, -19.82f, 0.56f)
                arcToRelative(4.54f, 4.54f, 0f, false, false, -2f, 3.67f)
                curveToRelative(-0.11f, 0.9f, -0.13f, 1.08f, 1.12f, 1.9f)
                curveToRelative(2.31f, 1.49f, 6.45f, 2.68f, 10.45f, 3.84f)
                curveTo(201.48f, 174.17f, 218f, 179f, 215.79f, 196.31f)
                close()
            }
        }.build()
        return _FileXls!!
    }

@Suppress("ObjectPropertyName")
private var _FileXls: ImageVector? = null
