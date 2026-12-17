package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Ifl: ImageVector
    get() {
        if (_Ifl != null) {
            return _Ifl!!
        }
        _Ifl = ImageVector.Builder(
            name = "Ifl",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(690f, 690f)
                quadTo(707f, 673f, 707f, 648f)
                quadTo(707f, 623f, 690f, 606f)
                quadTo(673f, 589f, 648f, 589f)
                quadTo(623f, 589f, 606f, 606f)
                quadTo(589f, 623f, 589f, 648f)
                quadTo(589f, 673f, 606f, 690f)
                quadTo(623f, 707f, 648f, 707f)
                quadTo(673f, 707f, 690f, 690f)
                close()
                moveTo(520f, 520f)
                quadTo(537f, 503f, 537f, 478f)
                quadTo(537f, 453f, 520f, 436f)
                quadTo(503f, 419f, 478f, 419f)
                quadTo(453f, 419f, 436f, 436f)
                quadTo(419f, 453f, 419f, 478f)
                quadTo(419f, 503f, 436f, 520f)
                quadTo(453f, 537f, 478f, 537f)
                quadTo(503f, 537f, 520f, 520f)
                close()
                moveTo(354f, 354f)
                quadTo(371f, 337f, 371f, 312f)
                quadTo(371f, 287f, 354f, 270f)
                quadTo(337f, 253f, 312f, 253f)
                quadTo(287f, 253f, 270f, 270f)
                quadTo(253f, 287f, 253f, 312f)
                quadTo(253f, 337f, 270f, 354f)
                quadTo(287f, 371f, 312f, 371f)
                quadTo(337f, 371f, 354f, 354f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _Ifl!!
    }

@Suppress("ObjectPropertyName")
private var _Ifl: ImageVector? = null
