package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.DoorSensor: ImageVector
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
                moveTo(280f, 840f)
                lineTo(280f, 660f)
                lineTo(540f, 660f)
                lineTo(540f, 540f)
                lineTo(280f, 540f)
                lineTo(280f, 120f)
                lineTo(680f, 120f)
                lineTo(680f, 840f)
                lineTo(280f, 840f)
                close()
                moveTo(160f, 630f)
                lineTo(160f, 570f)
                lineTo(510f, 570f)
                lineTo(510f, 630f)
                lineTo(160f, 630f)
                close()
                moveTo(501.5f, 381.32f)
                quadTo(510f, 372.65f, 510f, 359.82f)
                quadTo(510f, 347f, 501.32f, 338.5f)
                quadTo(492.65f, 330f, 479.82f, 330f)
                quadTo(467f, 330f, 458.5f, 338.68f)
                quadTo(450f, 347.35f, 450f, 360.18f)
                quadTo(450f, 373f, 458.68f, 381.5f)
                quadTo(467.35f, 390f, 480.18f, 390f)
                quadTo(493f, 390f, 501.5f, 381.32f)
                close()
                moveTo(780f, 350f)
                lineTo(780f, 130f)
                lineTo(840f, 130f)
                lineTo(840f, 350f)
                lineTo(780f, 350f)
                close()
            }
        }.build()
        return _DoorSensor!!
    }

@Suppress("ObjectPropertyName")
private var _DoorSensor: ImageVector? = null
