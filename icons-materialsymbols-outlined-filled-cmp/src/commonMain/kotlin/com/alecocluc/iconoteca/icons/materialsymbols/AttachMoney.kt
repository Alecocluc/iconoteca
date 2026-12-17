package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AttachMoney: ImageVector
    get() {
        if (_AttachMoney != null) {
            return _AttachMoney!!
        }
        _AttachMoney = ImageVector.Builder(
            name = "AttachMoney",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(451f, 840f)
                lineTo(451f, 756f)
                quadTo(394f, 746f, 357.5f, 712.5f)
                quadTo(321f, 679f, 305f, 628f)
                lineTo(361f, 605f)
                quadTo(378f, 653f, 410f, 676.5f)
                quadTo(442f, 700f, 487f, 700f)
                quadTo(535f, 700f, 566f, 676f)
                quadTo(597f, 652f, 597f, 610f)
                quadTo(597f, 566f, 569.5f, 542f)
                quadTo(542f, 518f, 466f, 493f)
                quadTo(394f, 470f, 358.5f, 432f)
                quadTo(323f, 394f, 323f, 337f)
                quadTo(323f, 282f, 358.5f, 245f)
                quadTo(394f, 208f, 451f, 203f)
                lineTo(451f, 120f)
                lineTo(511f, 120f)
                lineTo(511f, 203f)
                quadTo(556f, 208f, 588.5f, 232.5f)
                quadTo(621f, 257f, 638f, 295f)
                lineTo(582f, 319f)
                quadTo(568f, 287f, 544.5f, 272.5f)
                quadTo(521f, 258f, 483f, 258f)
                quadTo(437f, 258f, 410f, 279f)
                quadTo(383f, 300f, 383f, 336f)
                quadTo(383f, 374f, 413f, 397.5f)
                quadTo(443f, 421f, 524f, 446f)
                quadTo(592f, 467f, 624.5f, 506.5f)
                quadTo(657f, 546f, 657f, 606f)
                quadTo(657f, 669f, 620f, 707.5f)
                quadTo(583f, 746f, 511f, 757f)
                lineTo(511f, 840f)
                lineTo(451f, 840f)
                close()
            }
        }.build()
        return _AttachMoney!!
    }

@Suppress("ObjectPropertyName")
private var _AttachMoney: ImageVector? = null
