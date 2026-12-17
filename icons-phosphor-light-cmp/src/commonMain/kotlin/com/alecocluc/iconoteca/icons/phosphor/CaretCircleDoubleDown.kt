package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CaretCircleDoubleDown: ImageVector
    get() {
        if (_CaretCircleDoubleDown != null) {
            return _CaretCircleDoubleDown!!
        }
        _CaretCircleDoubleDown = ImageVector.Builder(
            name = "CaretCircleDoubleDown",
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
                moveTo(164.24f, 83.76f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(128f, 111.51f)
                lineToRelative(27.76f, -27.75f)
                arcTo(6f, 6f, 0f, false, true, 164.24f, 83.76f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(128f, 167.51f)
                lineToRelative(27.76f, -27.75f)
                arcTo(6f, 6f, 0f, false, true, 164.24f, 139.76f)
                close()
            }
        }.build()
        return _CaretCircleDoubleDown!!
    }

@Suppress("ObjectPropertyName")
private var _CaretCircleDoubleDown: ImageVector? = null
