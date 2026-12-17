package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.InkEraserOff: ImageVector
    get() {
        if (_InkEraserOff != null) {
            return _InkEraserOff!!
        }
        _InkEraserOff = ImageVector.Builder(
            name = "InkEraserOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(792f, 877f)
                lineTo(605f, 691f)
                lineTo(520f, 781f)
                quadTo(512f, 790f, 501f, 795f)
                quadTo(490f, 800f, 477f, 800f)
                lineTo(204f, 800f)
                quadTo(192f, 800f, 180.5f, 795.5f)
                quadTo(169f, 791f, 161f, 782f)
                lineTo(98f, 716f)
                quadTo(80f, 699f, 80.5f, 674.5f)
                quadTo(81f, 650f, 97f, 633f)
                lineTo(313f, 399f)
                lineTo(82f, 168f)
                quadTo(73f, 159f, 73f, 146.5f)
                quadTo(73f, 134f, 82f, 125f)
                quadTo(91f, 116f, 103.5f, 116f)
                quadTo(116f, 116f, 125f, 125f)
                lineTo(835f, 835f)
                quadTo(844f, 844f, 844f, 856f)
                quadTo(844f, 868f, 835f, 877f)
                quadTo(826f, 886f, 813.5f, 886f)
                quadTo(801f, 886f, 792f, 877f)
                close()
                moveTo(860f, 392f)
                quadTo(861f, 403f, 857f, 414f)
                quadTo(853f, 425f, 844f, 434f)
                lineTo(709f, 579f)
                quadTo(700f, 588f, 687.5f, 588.5f)
                quadTo(675f, 589f, 666f, 580f)
                lineTo(415f, 329f)
                quadTo(407f, 321f, 406.5f, 309f)
                quadTo(406f, 297f, 414f, 288f)
                lineTo(555f, 135f)
                quadTo(563f, 126f, 573.5f, 122f)
                quadTo(584f, 118f, 595f, 118f)
                quadTo(606f, 118f, 617.5f, 122f)
                quadTo(629f, 126f, 637f, 135f)
                lineTo(842f, 350f)
                quadTo(851f, 358f, 855.5f, 369.5f)
                quadTo(860f, 381f, 860f, 392f)
                close()
            }
        }.build()
        return _InkEraserOff!!
    }

@Suppress("ObjectPropertyName")
private var _InkEraserOff: ImageVector? = null
