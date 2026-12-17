package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AirlineSeatFlatAngled: ImageVector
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
                moveTo(377f, 481f)
                lineTo(442f, 302f)
                quadTo(450f, 279f, 473f, 269f)
                quadTo(496f, 259f, 519f, 267f)
                lineTo(809f, 372f)
                quadTo(868f, 393f, 894f, 449.5f)
                quadTo(920f, 506f, 899f, 566f)
                lineTo(865f, 659f)
                quadTo(860f, 671f, 849.5f, 676.5f)
                quadTo(839f, 682f, 827f, 677f)
                lineTo(395f, 519f)
                quadTo(383f, 514f, 377.5f, 503.5f)
                quadTo(372f, 493f, 377f, 481f)
                close()
                moveTo(786f, 789f)
                lineTo(91f, 535f)
                quadTo(80f, 530f, 74f, 519f)
                quadTo(68f, 508f, 73f, 497f)
                quadTo(78f, 485f, 89f, 479.5f)
                quadTo(100f, 474f, 111f, 479f)
                lineTo(807f, 732f)
                quadTo(819f, 737f, 824f, 747.5f)
                quadTo(829f, 758f, 825f, 770f)
                quadTo(820f, 782f, 809f, 788f)
                quadTo(798f, 794f, 786f, 789f)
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
