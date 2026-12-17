package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FlightClass: ImageVector
    get() {
        if (_FlightClass != null) {
            return _FlightClass!!
        }
        _FlightClass = ImageVector.Builder(
            name = "FlightClass",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(550f, 520f)
                quadTo(521.13f, 520f, 500.56f, 499.44f)
                quadTo(480f, 478.87f, 480f, 450f)
                lineTo(480f, 230f)
                quadTo(480f, 201.12f, 500.56f, 180.56f)
                quadTo(521.13f, 160f, 550f, 160f)
                lineTo(650f, 160f)
                quadTo(678.88f, 160f, 699.44f, 180.56f)
                quadTo(720f, 201.12f, 720f, 230f)
                lineTo(720f, 450f)
                quadTo(720f, 478.87f, 699.44f, 499.44f)
                quadTo(678.88f, 520f, 650f, 520f)
                lineTo(550f, 520f)
                close()
                moveTo(540f, 460f)
                lineTo(660f, 460f)
                lineTo(660f, 220f)
                lineTo(540f, 220f)
                lineTo(540f, 460f)
                close()
                moveTo(372f, 720f)
                quadTo(349f, 720f, 330f, 706.5f)
                quadTo(311f, 693f, 305f, 670f)
                lineTo(202.06f, 325.19f)
                quadTo(200f, 320f, 200f, 316.5f)
                lineTo(200f, 190f)
                quadTo(200f, 177.25f, 208.68f, 168.62f)
                quadTo(217.35f, 160f, 230.18f, 160f)
                quadTo(243f, 160f, 251.5f, 168.62f)
                quadTo(260f, 177.25f, 260f, 190f)
                lineTo(260f, 308f)
                lineTo(365f, 660f)
                lineTo(690f, 660f)
                quadTo(702.75f, 660f, 711.38f, 668.68f)
                quadTo(720f, 677.35f, 720f, 690.18f)
                quadTo(720f, 703f, 711.38f, 711.5f)
                quadTo(702.75f, 720f, 690f, 720f)
                lineTo(372f, 720f)
                close()
                moveTo(350f, 840f)
                quadTo(337.25f, 840f, 328.63f, 831.32f)
                quadTo(320f, 822.65f, 320f, 809.82f)
                quadTo(320f, 797f, 328.63f, 788.5f)
                quadTo(337.25f, 780f, 350f, 780f)
                lineTo(690f, 780f)
                quadTo(702.75f, 780f, 711.38f, 788.68f)
                quadTo(720f, 797.35f, 720f, 810.18f)
                quadTo(720f, 823f, 711.38f, 831.5f)
                quadTo(702.75f, 840f, 690f, 840f)
                lineTo(350f, 840f)
                close()
                moveTo(540f, 220f)
                lineTo(660f, 220f)
                lineTo(540f, 220f)
                close()
            }
        }.build()
        return _FlightClass!!
    }

@Suppress("ObjectPropertyName")
private var _FlightClass: ImageVector? = null
