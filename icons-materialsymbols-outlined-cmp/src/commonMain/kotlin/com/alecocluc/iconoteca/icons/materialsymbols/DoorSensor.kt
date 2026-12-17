package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.DoorSensor: ImageVector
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
                quadTo(315.25f, 840f, 297.63f, 822.37f)
                quadTo(280f, 804.75f, 280f, 780f)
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
                moveTo(810f, 350f)
                quadTo(798f, 350f, 789f, 341f)
                quadTo(780f, 332f, 780f, 320f)
                lineTo(780f, 160f)
                quadTo(780f, 147.25f, 789f, 138.62f)
                quadTo(798f, 130f, 810.5f, 130f)
                quadTo(823f, 130f, 831.5f, 138.62f)
                quadTo(840f, 147.25f, 840f, 160f)
                lineTo(840f, 320f)
                quadTo(840f, 332f, 831.38f, 341f)
                quadTo(822.75f, 350f, 810f, 350f)
                close()
                moveTo(190f, 630f)
                quadTo(178f, 630f, 169f, 621f)
                quadTo(160f, 612f, 160f, 599.5f)
                quadTo(160f, 587f, 169f, 578.5f)
                quadTo(178f, 570f, 190f, 570f)
                lineTo(480f, 570f)
                quadTo(492.75f, 570f, 501.38f, 578.62f)
                quadTo(510f, 587.25f, 510f, 600f)
                quadTo(510f, 612f, 501.38f, 621f)
                quadTo(492.75f, 630f, 480f, 630f)
                lineTo(190f, 630f)
                close()
            }
        }.build()
        return _DoorSensor!!
    }

@Suppress("ObjectPropertyName")
private var _DoorSensor: ImageVector? = null
