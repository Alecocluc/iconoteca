package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DataSaverOn: ImageVector
    get() {
        if (_DataSaverOn != null) {
            return _DataSaverOn!!
        }
        _DataSaverOn = ImageVector.Builder(
            name = "DataSaverOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 481f)
                quadTo(80f, 323f, 186.5f, 209f)
                quadTo(293f, 95f, 451f, 83f)
                lineTo(451f, 185f)
                quadTo(336f, 196f, 259f, 280.5f)
                quadTo(182f, 365f, 182f, 481f)
                quadTo(182f, 605f, 269f, 691.5f)
                quadTo(356f, 778f, 480f, 778f)
                quadTo(552f, 778f, 616f, 745.5f)
                quadTo(680f, 713f, 725f, 654f)
                lineTo(813f, 705f)
                quadTo(755f, 788f, 667.5f, 834f)
                quadTo(580f, 880f, 480f, 880f)
                close()
                moveTo(450f, 629f)
                lineTo(450f, 508f)
                lineTo(329f, 508f)
                lineTo(329f, 448f)
                lineTo(450f, 448f)
                lineTo(450f, 327f)
                lineTo(510f, 327f)
                lineTo(510f, 448f)
                lineTo(630f, 448f)
                lineTo(630f, 508f)
                lineTo(510f, 508f)
                lineTo(510f, 629f)
                lineTo(450f, 629f)
                close()
                moveTo(842f, 651f)
                lineTo(754f, 602f)
                quadTo(766f, 571f, 772f, 540.5f)
                quadTo(778f, 510f, 778f, 480f)
                quadTo(778f, 364f, 701.5f, 279f)
                quadTo(625f, 194f, 511f, 184f)
                lineTo(511f, 82f)
                quadTo(668f, 93f, 774f, 206.5f)
                quadTo(880f, 320f, 880f, 476f)
                quadTo(880f, 521f, 870.5f, 564.5f)
                quadTo(861f, 608f, 842f, 651f)
                close()
            }
        }.build()
        return _DataSaverOn!!
    }

@Suppress("ObjectPropertyName")
private var _DataSaverOn: ImageVector? = null
