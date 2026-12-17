package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FileTsx: ImageVector
    get() {
        if (_FileTsx != null) {
            return _FileTsx!!
        }
        _FileTsx = ImageVector.Builder(
            name = "FileTsx",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.66f, 82.34f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 82.34f)
                close()
                moveTo(152f, 88f)
                verticalLineTo(44f)
                lineToRelative(44f, 44f)
                close()
                moveToRelative(62.51f, 68.65f)
                lineTo(197.83f, 180f)
                lineToRelative(16.68f, 23.35f)
                arcToRelative(8f, 8f, 0f, false, true, -13f, 9.3f)
                lineTo(188f, 193.76f)
                lineToRelative(-13.49f, 18.89f)
                arcToRelative(8f, 8f, 0f, true, true, -13f, -9.3f)
                lineTo(178.17f, 180f)
                lineToRelative(-16.68f, -23.35f)
                arcToRelative(8f, 8f, 0f, false, true, 13f, -9.3f)
                lineTo(188f, 166.24f)
                lineToRelative(13.49f, -18.89f)
                arcToRelative(8f, 8f, 0f, false, true, 13f, 9.3f)
                close()
                moveToRelative(-66.7f, 39.66f)
                arcToRelative(20.82f, 20.82f, 0f, false, true, -9.19f, 15.23f)
                curveTo(133.43f, 215f, 127f, 216f, 121.13f, 216f)
                arcTo(60.43f, 60.43f, 0f, false, true, 106f, 214f)
                arcToRelative(8f, 8f, 0f, true, true, 4.3f, -15.41f)
                curveToRelative(4.38f, 1.21f, 15f, 2.71f, 19.55f, -0.35f)
                curveToRelative(0.88f, -0.6f, 1.83f, -1.52f, 2.14f, -3.93f)
                curveToRelative(0.34f, -2.67f, -0.72f, -4.1f, -12.78f, -7.59f)
                curveToRelative(-9.35f, -2.7f, -25f, -7.23f, -23f, -23.12f)
                arcToRelative(20.58f, 20.58f, 0f, false, true, 9f, -14.94f)
                curveToRelative(11.85f, -8f, 30.72f, -3.31f, 32.84f, -2.76f)
                arcToRelative(8f, 8f, 0f, false, true, -4.07f, 15.48f)
                curveToRelative(-4.49f, -1.17f, -15.23f, -2.56f, -19.83f, 0.56f)
                arcToRelative(4.54f, 4.54f, 0f, false, false, -2f, 3.67f)
                curveToRelative(-0.12f, 0.9f, -0.14f, 1.08f, 1.11f, 1.9f)
                curveToRelative(2.31f, 1.49f, 6.45f, 2.68f, 10.45f, 3.84f)
                curveTo(133.49f, 174.17f, 150f, 179f, 147.81f, 196.31f)
                close()
                moveTo(88f, 152f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(68f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(160f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(80f)
                arcTo(8f, 8f, 0f, false, true, 88f, 152f)
                close()
            }
        }.build()
        return _FileTsx!!
    }

@Suppress("ObjectPropertyName")
private var _FileTsx: ImageVector? = null
