package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.EnergySavingsLeaf: ImageVector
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
                moveTo(416f, 686f)
                lineTo(634f, 490f)
                lineTo(622f, 454f)
                lineTo(460f, 438f)
                lineTo(565f, 295f)
                lineTo(545f, 273f)
                lineTo(327f, 469f)
                lineTo(339f, 505f)
                lineTo(501f, 521f)
                lineTo(394f, 664f)
                lineTo(416f, 686f)
                close()
                moveTo(480f, 840f)
                quadTo(413f, 840f, 354f, 817.5f)
                quadTo(295f, 795f, 247f, 755f)
                lineTo(150f, 852f)
                lineTo(108f, 810f)
                lineTo(205f, 713f)
                quadTo(165f, 665f, 142.5f, 606f)
                quadTo(120f, 547f, 120f, 480f)
                quadTo(120f, 330f, 225f, 225f)
                quadTo(330f, 120f, 480f, 120f)
                lineTo(840f, 120f)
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
