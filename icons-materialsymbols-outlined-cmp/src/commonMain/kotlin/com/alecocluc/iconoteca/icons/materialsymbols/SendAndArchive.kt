package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SendAndArchive: ImageVector
    get() {
        if (_SendAndArchive != null) {
            return _SendAndArchive!!
        }
        _SendAndArchive = ImageVector.Builder(
            name = "SendAndArchive",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(690f, 804f)
                lineTo(803f, 691f)
                lineTo(782f, 670f)
                lineTo(705f, 747f)
                lineTo(705f, 576f)
                lineTo(675f, 576f)
                lineTo(675f, 747f)
                lineTo(598f, 670f)
                lineTo(577f, 691f)
                lineTo(690f, 804f)
                close()
                moveTo(120f, 800f)
                lineTo(120f, 160f)
                lineTo(784f, 440f)
                lineTo(725f, 440f)
                quadTo(701f, 440f, 679.5f, 441f)
                quadTo(658f, 442f, 642f, 445f)
                lineTo(180f, 250f)
                lineTo(180f, 418f)
                lineTo(422f, 480f)
                lineTo(180f, 540f)
                lineTo(180f, 707f)
                lineTo(462f, 589f)
                quadTo(454f, 606f, 448.5f, 628.5f)
                quadTo(443f, 651f, 441f, 665f)
                lineTo(120f, 800f)
                close()
                moveTo(556f, 824.5f)
                quadTo(500f, 769f, 500f, 691f)
                quadTo(500f, 612f, 556f, 556f)
                quadTo(612f, 500f, 690f, 500f)
                quadTo(768f, 500f, 824f, 556f)
                quadTo(880f, 612f, 880f, 691f)
                quadTo(880f, 769f, 824f, 824.5f)
                quadTo(768f, 880f, 690f, 880f)
                quadTo(612f, 880f, 556f, 824.5f)
                close()
                moveTo(180f, 589f)
                lineTo(180f, 250f)
                lineTo(180f, 707f)
                lineTo(180f, 589f)
                close()
            }
        }.build()
        return _SendAndArchive!!
    }

@Suppress("ObjectPropertyName")
private var _SendAndArchive: ImageVector? = null
