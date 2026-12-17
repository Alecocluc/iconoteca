package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SwitchCamera: ImageVector
    get() {
        if (_SwitchCamera != null) {
            return _SwitchCamera!!
        }
        _SwitchCamera = ImageVector.Builder(
            name = "SwitchCamera",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 267f)
                quadTo(80f, 244f, 98f, 225.5f)
                quadTo(116f, 207f, 140f, 207f)
                lineTo(287f, 207f)
                lineTo(342f, 141f)
                quadTo(350f, 130f, 362f, 125f)
                quadTo(374f, 120f, 388f, 120f)
                lineTo(572f, 120f)
                quadTo(586f, 120f, 598f, 125f)
                quadTo(610f, 130f, 618f, 141f)
                lineTo(673f, 207f)
                lineTo(820f, 207f)
                quadTo(843f, 207f, 861.5f, 225.5f)
                quadTo(880f, 244f, 880f, 267f)
                lineTo(880f, 780f)
                quadTo(880f, 804f, 861.5f, 822f)
                quadTo(843f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 267f)
                lineTo(645f, 267f)
                lineTo(572f, 180f)
                lineTo(388f, 180f)
                lineTo(315f, 267f)
                lineTo(140f, 267f)
                lineTo(140f, 780f)
                close()
                moveTo(480f, 523f)
                close()
                moveTo(332f, 549f)
                lineTo(627f, 549f)
                lineTo(566f, 610f)
                quadTo(556f, 620f, 556f, 633.5f)
                quadTo(556f, 647f, 566f, 657f)
                quadTo(576f, 667f, 589.5f, 667f)
                quadTo(603f, 667f, 613f, 657f)
                lineTo(725f, 545f)
                quadTo(734f, 536f, 734f, 524f)
                quadTo(734f, 512f, 725f, 503f)
                lineTo(612f, 389f)
                quadTo(603f, 380f, 590f, 380f)
                quadTo(577f, 380f, 568f, 389f)
                quadTo(558f, 399f, 558f, 412f)
                quadTo(558f, 425f, 568f, 434f)
                lineTo(626f, 491f)
                lineTo(332f, 491f)
                lineTo(391f, 433f)
                quadTo(400f, 424f, 400f, 411.5f)
                quadTo(400f, 399f, 392f, 390f)
                quadTo(383f, 380f, 370f, 379.5f)
                quadTo(357f, 379f, 347f, 389f)
                lineTo(235f, 503f)
                quadTo(226f, 512f, 226f, 524f)
                quadTo(226f, 536f, 235f, 545f)
                lineTo(347f, 657f)
                quadTo(357f, 667f, 370f, 666.5f)
                quadTo(383f, 666f, 393f, 656f)
                quadTo(402f, 646f, 402f, 633f)
                quadTo(402f, 620f, 393f, 610f)
                lineTo(332f, 549f)
                close()
            }
        }.build()
        return _SwitchCamera!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchCamera: ImageVector? = null
