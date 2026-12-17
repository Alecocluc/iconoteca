package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Subtract: ImageVector
    get() {
        if (_Subtract != null) {
            return _Subtract!!
        }
        _Subtract = ImageVector.Builder(
            name = "Subtract",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172.91f, 83.08f)
                arcToRelative(78f, 78f, 0f, true, false, -89.83f, 89.83f)
                arcToRelative(78f, 78f, 0f, true, false, 89.83f, -89.83f)
                close()
                moveTo(226f, 160f)
                arcToRelative(65.31f, 65.31f, 0f, false, true, -0.62f, 8.9f)
                lineToRelative(-53.76f, -53.77f)
                arcTo(77.84f, 77.84f, 0f, false, false, 174f, 96f)
                curveToRelative(0f, -0.17f, 0f, -0.34f, 0f, -0.51f)
                arcTo(65.8f, 65.8f, 0f, false, true, 226f, 160f)
                close()
                moveToRelative(-79.29f, -4.81f)
                lineToRelative(55.5f, 55.5f)
                arcTo(66f, 66f, 0f, false, true, 182.52f, 222f)
                lineToRelative(-54.8f, -54.81f)
                arcTo(77.86f, 77.86f, 0f, false, false, 146.71f, 155.19f)
                close()
                moveToRelative(8.48f, -8.48f)
                arcToRelative(77.86f, 77.86f, 0f, false, false, 12f, -19f)
                lineTo(222f, 182.52f)
                arcToRelative(66f, 66f, 0f, false, true, -11.35f, 19.69f)
                close()
                moveTo(30f, 96f)
                arcToRelative(66f, 66f, 0f, true, true, 66f, 66f)
                arcTo(66.08f, 66.08f, 0f, false, true, 30f, 96f)
                close()
                moveToRelative(65.49f, 78f)
                horizontalLineTo(96f)
                arcToRelative(77.84f, 77.84f, 0f, false, false, 19.13f, -2.38f)
                lineToRelative(53.77f, 53.76f)
                arcTo(65.87f, 65.87f, 0f, false, true, 95.49f, 174f)
                close()
            }
        }.build()
        return _Subtract!!
    }

@Suppress("ObjectPropertyName")
private var _Subtract: ImageVector? = null
