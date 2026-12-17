package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CaretCircleUpDown: ImageVector
    get() {
        if (_CaretCircleUpDown != null) {
            return _CaretCircleUpDown!!
        }
        _CaretCircleUpDown = ImageVector.Builder(
            name = "CaretCircleUpDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveTo(164.24f, 99.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(128f, 80.49f)
                lineToRelative(-27.76f, 27.75f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(128f, 175.51f)
                lineToRelative(27.76f, -27.75f)
                arcTo(6f, 6f, 0f, false, true, 164.24f, 147.76f)
                close()
            }
        }.build()
        return _CaretCircleUpDown!!
    }

@Suppress("ObjectPropertyName")
private var _CaretCircleUpDown: ImageVector? = null
