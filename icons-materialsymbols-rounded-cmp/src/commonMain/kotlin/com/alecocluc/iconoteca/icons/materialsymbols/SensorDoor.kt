package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SensorDoor: ImageVector
    get() {
        if (_SensorDoor != null) {
            return _SensorDoor!!
        }
        _SensorDoor = ImageVector.Builder(
            name = "SensorDoor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 870f)
                quadTo(205.25f, 870f, 187.63f, 852.37f)
                quadTo(170f, 834.75f, 170f, 810f)
                lineTo(170f, 150f)
                quadTo(170f, 125.25f, 187.63f, 107.62f)
                quadTo(205.25f, 90f, 230f, 90f)
                lineTo(730f, 90f)
                quadTo(754.75f, 90f, 772.38f, 107.62f)
                quadTo(790f, 125.25f, 790f, 150f)
                lineTo(790f, 810f)
                quadTo(790f, 834.75f, 772.38f, 852.37f)
                quadTo(754.75f, 870f, 730f, 870f)
                lineTo(230f, 870f)
                close()
                moveTo(230f, 810f)
                lineTo(730f, 810f)
                lineTo(730f, 150f)
                lineTo(230f, 150f)
                lineTo(230f, 810f)
                close()
                moveTo(620.12f, 530f)
                quadTo(641f, 530f, 655.5f, 515.38f)
                quadTo(670f, 500.76f, 670f, 479.88f)
                quadTo(670f, 459f, 655.38f, 444.5f)
                quadTo(640.76f, 430f, 619.88f, 430f)
                quadTo(599f, 430f, 584.5f, 444.62f)
                quadTo(570f, 459.24f, 570f, 480.12f)
                quadTo(570f, 501f, 584.62f, 515.5f)
                quadTo(599.24f, 530f, 620.12f, 530f)
                close()
                moveTo(230f, 150f)
                lineTo(230f, 810f)
                lineTo(230f, 150f)
                close()
            }
        }.build()
        return _SensorDoor!!
    }

@Suppress("ObjectPropertyName")
private var _SensorDoor: ImageVector? = null
