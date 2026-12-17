package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CancelScheduleSend: ImageVector
    get() {
        if (_CancelScheduleSend != null) {
            return _CancelScheduleSend!!
        }
        _CancelScheduleSend = ImageVector.Builder(
            name = "CancelScheduleSend",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(621f, 783f)
                lineTo(690f, 715f)
                lineTo(758f, 783f)
                lineTo(781f, 760f)
                lineTo(712f, 691f)
                lineTo(783f, 620f)
                lineTo(760f, 597f)
                lineTo(690f, 667f)
                lineTo(620f, 597f)
                lineTo(597f, 620f)
                lineTo(667f, 690f)
                lineTo(597f, 760f)
                lineTo(621f, 783f)
                close()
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
            }
        }.build()
        return _CancelScheduleSend!!
    }

@Suppress("ObjectPropertyName")
private var _CancelScheduleSend: ImageVector? = null
