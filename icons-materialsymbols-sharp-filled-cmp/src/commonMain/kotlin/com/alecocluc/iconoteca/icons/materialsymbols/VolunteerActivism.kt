package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.VolunteerActivism: ImageVector
    get() {
        if (_VolunteerActivism != null) {
            return _VolunteerActivism!!
        }
        _VolunteerActivism = ImageVector.Builder(
            name = "VolunteerActivism",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 880f)
                lineTo(194f, 880f)
                lineTo(194f, 486f)
                lineTo(40f, 486f)
                lineTo(40f, 880f)
                close()
                moveTo(566f, 912f)
                lineTo(880f, 816f)
                lineTo(880f, 709f)
                lineTo(518f, 709f)
                lineTo(402f, 669f)
                lineTo(412f, 641f)
                lineTo(528f, 679f)
                lineTo(668f, 679f)
                lineTo(668f, 606f)
                lineTo(349f, 486f)
                lineTo(255f, 486f)
                lineTo(255f, 823f)
                lineTo(566f, 912f)
                close()
                moveTo(646f, 504f)
                lineTo(482f, 344f)
                quadTo(452f, 315f, 432f, 279.5f)
                quadTo(412f, 244f, 412f, 202f)
                quadTo(412f, 151f, 447.5f, 115.5f)
                quadTo(483f, 80f, 534f, 80f)
                quadTo(568f, 80f, 596f, 97.5f)
                quadTo(624f, 115f, 646f, 141f)
                quadTo(668f, 115f, 696f, 97.5f)
                quadTo(724f, 80f, 758f, 80f)
                quadTo(809f, 80f, 844.5f, 115.5f)
                quadTo(880f, 151f, 880f, 202f)
                quadTo(880f, 244f, 860f, 279.5f)
                quadTo(840f, 315f, 810f, 344f)
                lineTo(646f, 504f)
                close()
            }
        }.build()
        return _VolunteerActivism!!
    }

@Suppress("ObjectPropertyName")
private var _VolunteerActivism: ImageVector? = null
