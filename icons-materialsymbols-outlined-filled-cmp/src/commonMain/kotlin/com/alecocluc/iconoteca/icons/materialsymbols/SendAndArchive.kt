package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SendAndArchive: ImageVector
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
                moveTo(120f, 800f)
                lineTo(120f, 555f)
                lineTo(422f, 480f)
                lineTo(120f, 403f)
                lineTo(120f, 160f)
                lineTo(784f, 440f)
                lineTo(690f, 440f)
                quadTo(593f, 440f, 522f, 504f)
                quadTo(451f, 568f, 441f, 665f)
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
            }
        }.build()
        return _SendAndArchive!!
    }

@Suppress("ObjectPropertyName")
private var _SendAndArchive: ImageVector? = null
