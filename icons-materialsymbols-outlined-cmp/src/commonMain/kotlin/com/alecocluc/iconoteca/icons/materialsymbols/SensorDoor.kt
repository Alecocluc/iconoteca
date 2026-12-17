package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SensorDoor: ImageVector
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
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(620.5f, 530f)
                quadTo(641f, 530f, 655.5f, 515f)
                quadTo(670f, 500f, 670f, 479.5f)
                quadTo(670f, 459f, 655.42f, 444.5f)
                quadTo(640.83f, 430f, 620f, 430f)
                quadTo(600f, 430f, 585f, 444.58f)
                quadTo(570f, 459.17f, 570f, 480f)
                quadTo(570f, 500f, 585f, 515f)
                quadTo(600f, 530f, 620.5f, 530f)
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
