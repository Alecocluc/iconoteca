package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DoorSensor: ImageVector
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
                moveTo(340f, 840f)
                quadTo(315.25f, 840f, 297.63f, 822.37f)
                quadTo(280f, 804.75f, 280f, 780f)
                lineTo(280f, 660f)
                lineTo(480f, 660f)
                quadTo(504.75f, 660f, 522.38f, 642.32f)
                quadTo(540f, 624.65f, 540f, 599.82f)
                quadTo(540f, 575f, 522.38f, 557.5f)
                quadTo(504.75f, 540f, 480f, 540f)
                lineTo(280f, 540f)
                lineTo(280f, 180f)
                quadTo(280f, 155.25f, 297.63f, 137.62f)
                quadTo(315.25f, 120f, 340f, 120f)
                lineTo(620f, 120f)
                quadTo(644.75f, 120f, 662.38f, 137.62f)
                quadTo(680f, 155.25f, 680f, 180f)
                lineTo(680f, 780f)
                quadTo(680f, 804.75f, 662.38f, 822.37f)
                quadTo(644.75f, 840f, 620f, 840f)
                lineTo(340f, 840f)
                close()
                moveTo(190f, 630f)
                quadTo(177.25f, 630f, 168.63f, 621.32f)
                quadTo(160f, 612.65f, 160f, 599.82f)
                quadTo(160f, 587f, 168.63f, 578.5f)
                quadTo(177.25f, 570f, 190f, 570f)
                lineTo(480f, 570f)
                quadTo(492.75f, 570f, 501.38f, 578.68f)
                quadTo(510f, 587.35f, 510f, 600.18f)
                quadTo(510f, 613f, 501.38f, 621.5f)
                quadTo(492.75f, 630f, 480f, 630f)
                lineTo(190f, 630f)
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
                moveTo(788.5f, 341.37f)
                quadTo(780f, 332.75f, 780f, 320f)
                lineTo(780f, 160f)
                quadTo(780f, 147.25f, 788.68f, 138.62f)
                quadTo(797.35f, 130f, 810.18f, 130f)
                quadTo(823f, 130f, 831.5f, 138.62f)
                quadTo(840f, 147.25f, 840f, 160f)
                lineTo(840f, 320f)
                quadTo(840f, 332.75f, 831.32f, 341.37f)
                quadTo(822.65f, 350f, 809.82f, 350f)
                quadTo(797f, 350f, 788.5f, 341.37f)
                close()
            }
        }.build()
        return _DoorSensor!!
    }

@Suppress("ObjectPropertyName")
private var _DoorSensor: ImageVector? = null
