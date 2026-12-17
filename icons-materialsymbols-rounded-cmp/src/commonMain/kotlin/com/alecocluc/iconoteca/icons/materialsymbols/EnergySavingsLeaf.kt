package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.EnergySavingsLeaf: ImageVector
    get() {
        if (_EnergySavingsLeaf != null) {
            return _EnergySavingsLeaf!!
        }
        _EnergySavingsLeaf = ImageVector.Builder(
            name = "EnergySavingsLeaf",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 780f)
                quadTo(605f, 780f, 692.5f, 692.5f)
                quadTo(780f, 605f, 780f, 480f)
                lineTo(780f, 180f)
                lineTo(480f, 180f)
                quadTo(355f, 180f, 267.5f, 267.5f)
                quadTo(180f, 355f, 180f, 480f)
                quadTo(180f, 605f, 267.5f, 692.5f)
                quadTo(355f, 780f, 480f, 780f)
                close()
                moveTo(427f, 675f)
                lineTo(634f, 490f)
                quadTo(644f, 481f, 640f, 468.5f)
                quadTo(636f, 456f, 622f, 454f)
                lineTo(460f, 438f)
                lineTo(557f, 305f)
                quadTo(561f, 300f, 560.5f, 294.5f)
                quadTo(560f, 289f, 556f, 284f)
                quadTo(551f, 279f, 544.5f, 279f)
                quadTo(538f, 279f, 533f, 284f)
                lineTo(327f, 469f)
                quadTo(317f, 478f, 321f, 490.5f)
                quadTo(325f, 503f, 339f, 505f)
                lineTo(501f, 521f)
                lineTo(403f, 654f)
                quadTo(399f, 659f, 399.5f, 664.5f)
                quadTo(400f, 670f, 405f, 675f)
                quadTo(410f, 680f, 416f, 680f)
                quadTo(422f, 680f, 427f, 675f)
                close()
                moveTo(480f, 840f)
                quadTo(413f, 840f, 354f, 817.5f)
                quadTo(295f, 795f, 247f, 755f)
                lineTo(171f, 831f)
                quadTo(166f, 836f, 161f, 838f)
                quadTo(156f, 840f, 150f, 840f)
                quadTo(138f, 840f, 129f, 831f)
                quadTo(120f, 822f, 120f, 810f)
                quadTo(120f, 804f, 122f, 799f)
                quadTo(124f, 794f, 129f, 789f)
                lineTo(205f, 713f)
                quadTo(165f, 665f, 142.5f, 606f)
                quadTo(120f, 547f, 120f, 480f)
                quadTo(120f, 330f, 225f, 225f)
                quadTo(330f, 120f, 480f, 120f)
                lineTo(780f, 120f)
                quadTo(805f, 120f, 822.5f, 137.5f)
                quadTo(840f, 155f, 840f, 180f)
                lineTo(840f, 480f)
                quadTo(840f, 630f, 735f, 735f)
                quadTo(630f, 840f, 480f, 840f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _EnergySavingsLeaf!!
    }

@Suppress("ObjectPropertyName")
private var _EnergySavingsLeaf: ImageVector? = null
