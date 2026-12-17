package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Translate: ImageVector
    get() {
        if (_Translate != null) {
            return _Translate!!
        }
        _Translate = ImageVector.Builder(
            name = "Translate",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.37f, 213.32f)
                lineToRelative(-56f, -112f)
                arcToRelative(6f, 6f, 0f, false, false, -10.74f, 0f)
                lineToRelative(-22.3f, 44.6f)
                arcTo(90f, 90f, 0f, false, true, 97f, 127.19f)
                arcTo(101.73f, 101.73f, 0f, false, false, 125.82f, 62f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(94f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(50f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(89.79f)
                arcTo(89.71f, 89.71f, 0f, false, true, 88f, 119.23f)
                arcTo(89.81f, 89.81f, 0f, false, true, 67.11f, 86f)
                arcTo(6f, 6f, 0f, true, false, 55.8f, 90f)
                arcTo(101.66f, 101.66f, 0f, false, false, 79f, 127.2f)
                arcTo(89.56f, 89.56f, 0f, false, true, 24f, 146f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                arcToRelative(101.55f, 101.55f, 0f, false, false, 64f, -22.63f)
                arcToRelative(102.11f, 102.11f, 0f, false, false, 54.53f, 22.17f)
                lineToRelative(-27.89f, 55.78f)
                arcToRelative(6f, 6f, 0f, false, false, 10.74f, 5.36f)
                lineTo(139.71f, 190f)
                horizontalLineToRelative(72.58f)
                lineToRelative(14.34f, 28.68f)
                arcTo(6f, 6f, 0f, false, false, 232f, 222f)
                arcToRelative(5.87f, 5.87f, 0f, false, false, 2.68f, -0.64f)
                arcTo(6f, 6f, 0f, false, false, 237.37f, 213.32f)
                close()
                moveTo(145.71f, 178f)
                lineTo(176f, 117.42f)
                lineTo(206.29f, 178f)
                close()
            }
        }.build()
        return _Translate!!
    }

@Suppress("ObjectPropertyName")
private var _Translate: ImageVector? = null
