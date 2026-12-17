package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Dress: ImageVector
    get() {
        if (_Dress != null) {
            return _Dress!!
        }
        _Dress = ImageVector.Builder(
            name = "Dress",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(66.26f, 80.23f)
                arcToRelative(15.26f, 15.26f, 0f, false, true, -1.65f, -12.17f)
                arcToRelative(15.54f, 15.54f, 0f, false, true, 2f, -4.76f)
                lineTo(88f, 32.7f)
                verticalLineTo(8f)
                arcToRelative(8f, 8f, 0f, false, true, 8.53f, -8f)
                arcTo(8.17f, 8.17f, 0f, false, true, 104f, 8.27f)
                verticalLineTo(32.42f)
                lineTo(109.25f, 39f)
                arcToRelative(23.91f, 23.91f, 0f, false, false, 19.13f, 9f)
                arcToRelative(24.67f, 24.67f, 0f, false, false, 18.71f, -9.43f)
                lineTo(152f, 32.42f)
                verticalLineTo(8f)
                arcToRelative(8f, 8f, 0f, false, true, 8.53f, -8f)
                arcTo(8.17f, 8.17f, 0f, false, true, 168f, 8.27f)
                verticalLineTo(32.7f)
                lineToRelative(21.42f, 30.6f)
                arcToRelative(15.54f, 15.54f, 0f, false, true, 2f, 4.76f)
                arcToRelative(15.26f, 15.26f, 0f, false, true, -1.65f, 12.17f)
                arcToRelative(1.74f, 1.74f, 0f, false, false, -0.11f, 0.18f)
                lineToRelative(-13.86f, 21.74f)
                arcTo(4f, 4f, 0f, false, true, 172.4f, 104f)
                horizontalLineTo(83.6f)
                arcToRelative(4f, 4f, 0f, false, true, -3.37f, -1.85f)
                lineTo(66.37f, 80.41f)
                arcTo(1.74f, 1.74f, 0f, false, false, 66.26f, 80.23f)
                close()
                moveToRelative(148.5f, 129.56f)
                arcToRelative(2.52f, 2.52f, 0f, false, false, -0.15f, -0.34f)
                lineTo(173.69f, 122.3f)
                arcToRelative(4f, 4f, 0f, false, false, -3.63f, -2.3f)
                horizontalLineTo(85.94f)
                arcToRelative(4f, 4f, 0f, false, false, -3.63f, 2.3f)
                lineTo(41.39f, 209.45f)
                arcToRelative(2.52f, 2.52f, 0f, false, false, -0.15f, 0.34f)
                arcTo(16.19f, 16.19f, 0f, false, false, 41.6f, 223f)
                arcTo(16f, 16f, 0f, false, false, 56f, 232f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 14.39f, -9f)
                arcTo(16.19f, 16.19f, 0f, false, false, 214.76f, 209.79f)
                close()
            }
        }.build()
        return _Dress!!
    }

@Suppress("ObjectPropertyName")
private var _Dress: ImageVector? = null
