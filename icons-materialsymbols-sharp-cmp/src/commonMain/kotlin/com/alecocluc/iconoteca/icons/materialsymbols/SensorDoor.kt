package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SensorDoor: ImageVector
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
                moveTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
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
                moveTo(220f, 820f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
            }
        }.build()
        return _SensorDoor!!
    }

@Suppress("ObjectPropertyName")
private var _SensorDoor: ImageVector? = null
