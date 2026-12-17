package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SensorDoor: ImageVector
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
                moveTo(170f, 870f)
                lineTo(170f, 150f)
                quadTo(170f, 126f, 188f, 108f)
                quadTo(206f, 90f, 230f, 90f)
                lineTo(730f, 90f)
                quadTo(754f, 90f, 772f, 108f)
                quadTo(790f, 126f, 790f, 150f)
                lineTo(790f, 870f)
                lineTo(170f, 870f)
                close()
                moveTo(620f, 530f)
                quadTo(641f, 530f, 655.5f, 515f)
                quadTo(670f, 500f, 670f, 480f)
                quadTo(670f, 459f, 655.5f, 444.5f)
                quadTo(641f, 430f, 620f, 430f)
                quadTo(600f, 430f, 585f, 444.5f)
                quadTo(570f, 459f, 570f, 480f)
                quadTo(570f, 500f, 585f, 515f)
                quadTo(600f, 530f, 620f, 530f)
                close()
            }
        }.build()
        return _SensorDoor!!
    }

@Suppress("ObjectPropertyName")
private var _SensorDoor: ImageVector? = null
