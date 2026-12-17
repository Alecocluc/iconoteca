package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DoorSensor: ImageVector
    get() {
        if (_DoorSensor != null) {
            return _DoorSensor!!
        }
        _DoorSensor = ImageVector.Builder(
            name = "DoorSensor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340f, 600f)
                lineTo(340f, 180f)
                lineTo(340f, 780f)
                lineTo(340f, 600f)
                close()
                moveTo(280f, 630f)
                lineTo(340f, 630f)
                lineTo(340f, 780f)
                lineTo(620f, 780f)
                lineTo(620f, 180f)
                lineTo(340f, 180f)
                lineTo(340f, 570f)
                lineTo(280f, 570f)
                lineTo(280f, 120f)
                lineTo(680f, 120f)
                lineTo(680f, 840f)
                lineTo(280f, 840f)
                lineTo(280f, 630f)
                close()
                moveTo(480.5f, 390f)
                quadTo(493f, 390f, 501.5f, 381f)
                quadTo(510f, 372f, 510f, 359.5f)
                quadTo(510f, 347f, 501.38f, 338.5f)
                quadTo(492.75f, 330f, 480f, 330f)
                quadTo(468f, 330f, 459f, 338.62f)
                quadTo(450f, 347.25f, 450f, 360f)
                quadTo(450f, 372f, 459f, 381f)
                quadTo(468f, 390f, 480.5f, 390f)
                close()
                moveTo(780f, 130f)
                lineTo(840f, 130f)
                lineTo(840f, 350f)
                lineTo(780f, 350f)
                lineTo(780f, 130f)
                close()
                moveTo(510f, 630f)
                lineTo(160f, 630f)
                lineTo(160f, 570f)
                lineTo(510f, 570f)
                lineTo(510f, 630f)
                close()
            }
        }.build()
        return _DoorSensor!!
    }

@Suppress("ObjectPropertyName")
private var _DoorSensor: ImageVector? = null
