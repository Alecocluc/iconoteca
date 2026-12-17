package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SearchOff: ImageVector
    get() {
        if (_SearchOff != null) {
            return _SearchOff!!
        }
        _SearchOff = ImageVector.Builder(
            name = "SearchOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 824f)
                quadTo(80f, 768f, 80f, 690f)
                quadTo(80f, 612f, 136f, 556f)
                quadTo(192f, 500f, 270f, 500f)
                quadTo(348f, 500f, 404f, 556f)
                quadTo(460f, 612f, 460f, 690f)
                quadTo(460f, 768f, 404f, 824f)
                quadTo(348f, 880f, 270f, 880f)
                quadTo(192f, 880f, 136f, 824f)
                close()
                moveTo(836f, 840f)
                lineTo(573f, 577f)
                quadTo(559f, 588f, 541.5f, 598.5f)
                quadTo(524f, 609f, 508f, 616f)
                quadTo(503f, 602f, 497f, 587.5f)
                quadTo(491f, 573f, 483f, 561f)
                quadTo(537f, 540f, 574.5f, 491.5f)
                quadTo(612f, 443f, 612f, 376f)
                quadTo(612f, 295f, 555f, 237.5f)
                quadTo(498f, 180f, 417f, 180f)
                quadTo(335f, 180f, 277.5f, 237.5f)
                quadTo(220f, 295f, 220f, 376f)
                quadTo(220f, 393f, 223.5f, 411.5f)
                quadTo(227f, 430f, 232f, 443f)
                quadTo(219f, 445f, 203f, 449.5f)
                quadTo(187f, 454f, 174f, 460f)
                quadTo(167f, 442f, 163.5f, 420f)
                quadTo(160f, 398f, 160f, 376f)
                quadTo(160f, 269f, 235f, 194.5f)
                quadTo(310f, 120f, 417f, 120f)
                quadTo(523f, 120f, 597.5f, 195f)
                quadTo(672f, 270f, 672f, 376f)
                quadTo(672f, 419f, 657f, 461f)
                quadTo(642f, 503f, 616f, 534f)
                lineTo(880f, 796f)
                lineTo(836f, 840f)
                close()
                moveTo(201f, 784f)
                lineTo(270f, 715f)
                lineTo(338f, 783f)
                lineTo(361f, 760f)
                lineTo(292f, 691f)
                lineTo(363f, 620f)
                lineTo(340f, 597f)
                lineTo(270f, 667f)
                lineTo(200f, 597f)
                lineTo(177f, 620f)
                lineTo(247f, 690f)
                lineTo(177f, 760f)
                lineTo(201f, 784f)
                close()
            }
        }.build()
        return _SearchOff!!
    }

@Suppress("ObjectPropertyName")
private var _SearchOff: ImageVector? = null
