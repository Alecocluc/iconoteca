package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LocalParking: ImageVector
    get() {
        if (_LocalParking != null) {
            return _LocalParking!!
        }
        _LocalParking = ImageVector.Builder(
            name = "LocalParking",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 584f)
                lineTo(360f, 780f)
                quadTo(360f, 805f, 342.5f, 822.5f)
                quadTo(325f, 840f, 300f, 840f)
                quadTo(275f, 840f, 257.5f, 822.5f)
                quadTo(240f, 805f, 240f, 780f)
                lineTo(240f, 180f)
                quadTo(240f, 155f, 257.5f, 137.5f)
                quadTo(275f, 120f, 300f, 120f)
                lineTo(528f, 120f)
                quadTo(626f, 120f, 693f, 187f)
                quadTo(760f, 254f, 760f, 352f)
                quadTo(760f, 450f, 693f, 517f)
                quadTo(626f, 584f, 528f, 584f)
                lineTo(360f, 584f)
                close()
                moveTo(360f, 464f)
                lineTo(528f, 464f)
                quadTo(576f, 464f, 608f, 432f)
                quadTo(640f, 400f, 640f, 352f)
                quadTo(640f, 304f, 608f, 272f)
                quadTo(576f, 240f, 528f, 240f)
                lineTo(360f, 240f)
                lineTo(360f, 464f)
                close()
            }
        }.build()
        return _LocalParking!!
    }

@Suppress("ObjectPropertyName")
private var _LocalParking: ImageVector? = null
