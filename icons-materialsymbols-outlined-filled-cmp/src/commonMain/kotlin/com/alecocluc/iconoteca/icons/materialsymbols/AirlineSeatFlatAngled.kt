package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AirlineSeatFlatAngled: ImageVector
    get() {
        if (_AirlineSeatFlatAngled != null) {
            return _AirlineSeatFlatAngled!!
        }
        _AirlineSeatFlatAngled = ImageVector.Builder(
            name = "AirlineSeatFlatAngled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(367f, 508f)
                lineTo(463f, 245f)
                lineTo(809f, 371f)
                quadTo(868f, 392f, 894f, 448.5f)
                quadTo(920f, 505f, 899f, 565f)
                lineTo(855f, 686f)
                lineTo(367f, 508f)
                close()
                moveTo(63f, 525f)
                lineTo(83f, 469f)
                lineTo(835f, 742f)
                lineTo(815f, 799f)
                lineTo(63f, 525f)
                close()
                moveTo(173f, 427f)
                quadTo(138f, 392f, 138f, 342f)
                quadTo(138f, 292f, 173f, 257f)
                quadTo(208f, 222f, 258f, 222f)
                quadTo(308f, 222f, 343f, 257f)
                quadTo(378f, 292f, 378f, 342f)
                quadTo(378f, 392f, 343f, 427f)
                quadTo(308f, 462f, 258f, 462f)
                quadTo(208f, 462f, 173f, 427f)
                close()
            }
        }.build()
        return _AirlineSeatFlatAngled!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatFlatAngled: ImageVector? = null
