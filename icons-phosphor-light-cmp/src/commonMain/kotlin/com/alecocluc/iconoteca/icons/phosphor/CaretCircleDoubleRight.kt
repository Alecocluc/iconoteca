package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CaretCircleDoubleRight: ImageVector
    get() {
        if (_CaretCircleDoubleRight != null) {
            return _CaretCircleDoubleRight!!
        }
        _CaretCircleDoubleRight = ImageVector.Builder(
            name = "CaretCircleDoubleRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200.12f, 55.87f)
                arcTo(102f, 102f, 0f, false, false, 55.87f, 200.12f)
                arcTo(102f, 102f, 0f, true, false, 200.12f, 55.87f)
                close()
                moveToRelative(-8.48f, 135.77f)
                arcToRelative(90f, 90f, 0f, true, true, 0f, -127.28f)
                arcTo(90.1f, 90.1f, 0f, false, true, 191.64f, 191.64f)
                close()
                moveToRelative(-67.4f, -67.88f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(111.51f, 128f)
                lineTo(83.76f, 100.24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                close()
                moveToRelative(56f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(167.51f, 128f)
                lineToRelative(-27.75f, -27.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                close()
            }
        }.build()
        return _CaretCircleDoubleRight!!
    }

@Suppress("ObjectPropertyName")
private var _CaretCircleDoubleRight: ImageVector? = null
