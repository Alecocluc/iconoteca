package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.UniversalCurrency: ImageVector
    get() {
        if (_UniversalCurrency != null) {
            return _UniversalCurrency!!
        }
        _UniversalCurrency = ImageVector.Builder(
            name = "UniversalCurrency",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 760f)
                lineTo(80f, 200f)
                lineTo(880f, 200f)
                lineTo(880f, 760f)
                lineTo(80f, 760f)
                close()
                moveTo(200f, 570f)
                lineTo(320f, 570f)
                quadTo(337f, 570f, 348.5f, 558.5f)
                quadTo(360f, 547f, 360f, 530f)
                lineTo(360f, 455f)
                quadTo(360f, 440.12f, 348f, 430.06f)
                quadTo(336f, 420f, 320f, 420f)
                lineTo(250f, 420f)
                lineTo(250f, 370f)
                lineTo(360f, 370f)
                lineTo(360f, 320f)
                lineTo(200f, 320f)
                lineTo(200f, 470f)
                lineTo(310f, 470f)
                lineTo(310f, 520f)
                lineTo(200f, 520f)
                lineTo(200f, 570f)
                close()
                moveTo(432f, 648f)
                lineTo(768f, 648f)
                lineTo(768f, 626f)
                quadTo(768f, 581f, 722.5f, 554f)
                quadTo(677f, 527f, 600f, 527f)
                quadTo(523f, 527f, 477.5f, 553.77f)
                quadTo(432f, 580.54f, 432f, 626f)
                lineTo(432f, 648f)
                close()
                moveTo(600f, 472f)
                quadTo(633f, 472f, 656.5f, 448.5f)
                quadTo(680f, 425f, 680f, 392f)
                quadTo(680f, 359f, 656.5f, 335.5f)
                quadTo(633f, 312f, 600f, 312f)
                quadTo(567f, 312f, 543.5f, 335.5f)
                quadTo(520f, 359f, 520f, 392f)
                quadTo(520f, 425f, 543.5f, 448.5f)
                quadTo(567f, 472f, 600f, 472f)
                close()
                moveTo(140f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 260f)
                lineTo(140f, 260f)
                lineTo(140f, 700f)
                close()
                moveTo(140f, 700f)
                lineTo(140f, 260f)
                lineTo(140f, 700f)
                close()
            }
        }.build()
        return _UniversalCurrency!!
    }

@Suppress("ObjectPropertyName")
private var _UniversalCurrency: ImageVector? = null
