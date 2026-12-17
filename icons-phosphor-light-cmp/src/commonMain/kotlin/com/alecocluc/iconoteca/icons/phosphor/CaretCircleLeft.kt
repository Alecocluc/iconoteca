package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CaretCircleLeft: ImageVector
    get() {
        if (_CaretCircleLeft != null) {
            return _CaretCircleLeft!!
        }
        _CaretCircleLeft = ImageVector.Builder(
            name = "CaretCircleLeft",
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
                moveTo(148.24f, 92.24f)
                lineTo(112.49f, 128f)
                lineToRelative(35.75f, 35.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineToRelative(-40f, -40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -8.48f)
                lineToRelative(40f, -40f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                close()
            }
        }.build()
        return _CaretCircleLeft!!
    }

@Suppress("ObjectPropertyName")
private var _CaretCircleLeft: ImageVector? = null
