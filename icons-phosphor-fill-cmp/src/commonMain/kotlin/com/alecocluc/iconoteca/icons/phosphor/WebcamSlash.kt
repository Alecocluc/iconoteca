package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.WebcamSlash: ImageVector
    get() {
        if (_WebcamSlash != null) {
            return _WebcamSlash!!
        }
        _WebcamSlash = ImageVector.Builder(
            name = "WebcamSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.92f, 210.62f)
                lineTo(158f, 149.12f)
                lineTo(53.92f, 34.62f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineTo(58.82f, 63.8f)
                arcTo(80f, 80f, 0f, false, false, 120f, 183.6f)
                verticalLineTo(200f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(197.19f)
                lineToRelative(4.89f, 5.38f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveTo(80f, 104f)
                arcToRelative(48.19f, 48.19f, 0f, false, true, 2.24f, -14.44f)
                lineTo(96f, 104.71f)
                arcToRelative(32f, 32f, 0f, false, false, 28.23f, 31.06f)
                lineTo(138f, 150.94f)
                arcTo(48f, 48f, 0f, false, true, 80f, 104f)
                close()
                moveToRelative(56f, 96f)
                verticalLineTo(183.59f)
                arcToRelative(79.91f, 79.91f, 0f, false, false, 25.44f, -6.91f)
                lineTo(182.64f, 200f)
                close()
                moveTo(86.56f, 46.74f)
                arcToRelative(8f, 8f, 0f, false, true, 2f, -12.34f)
                arcToRelative(80f, 80f, 0f, false, true, 105f, 115.5f)
                arcToRelative(8f, 8f, 0f, false, true, -6.05f, 3.39f)
                lineToRelative(-0.5f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -5.92f, -2.62f)
                lineTo(170f, 138.46f)
                arcToRelative(8f, 8f, 0f, false, true, -0.92f, -9.54f)
                arcToRelative(48f, 48f, 0f, false, false, -61.95f, -68.14f)
                arcTo(8f, 8f, 0f, false, true, 97.67f, 59f)
                close()
                moveTo(128f, 72f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, 32f)
                arcToRelative(35.18f, 35.18f, 0f, false, true, -0.19f, 3.55f)
                arcToRelative(8f, 8f, 0f, false, true, -13.88f, 4.5f)
                lineTo(121.69f, 85.38f)
                arcTo(8f, 8f, 0f, false, true, 127.49f, 72f)
                close()
            }
        }.build()
        return _WebcamSlash!!
    }

@Suppress("ObjectPropertyName")
private var _WebcamSlash: ImageVector? = null
