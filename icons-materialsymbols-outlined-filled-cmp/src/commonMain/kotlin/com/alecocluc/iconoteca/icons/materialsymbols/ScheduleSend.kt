package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ScheduleSend: ImageVector
    get() {
        if (_ScheduleSend != null) {
            return _ScheduleSend!!
        }
        _ScheduleSend = ImageVector.Builder(
            name = "ScheduleSend",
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
                moveTo(760f, 794f)
                lineTo(789f, 763f)
                lineTo(707f, 681f)
                lineTo(707f, 561f)
                lineTo(666f, 561f)
                lineTo(666f, 700f)
                lineTo(760f, 794f)
                close()
            }
        }.build()
        return _ScheduleSend!!
    }

@Suppress("ObjectPropertyName")
private var _ScheduleSend: ImageVector? = null
