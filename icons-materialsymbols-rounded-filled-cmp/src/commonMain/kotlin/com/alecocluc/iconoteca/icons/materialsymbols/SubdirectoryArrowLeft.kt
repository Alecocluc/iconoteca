package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SubdirectoryArrowLeft: ImageVector
    get() {
        if (_SubdirectoryArrowLeft != null) {
            return _SubdirectoryArrowLeft!!
        }
        _SubdirectoryArrowLeft = ImageVector.Builder(
            name = "SubdirectoryArrowLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(275f, 635f)
                lineTo(416f, 776f)
                quadTo(425f, 785f, 425f, 797f)
                quadTo(425f, 809f, 416f, 818f)
                quadTo(407f, 827f, 394.5f, 827f)
                quadTo(382f, 827f, 373f, 818f)
                lineTo(181f, 624f)
                quadTo(176f, 619f, 174f, 614f)
                quadTo(172f, 609f, 172f, 603f)
                quadTo(172f, 597f, 174f, 592f)
                quadTo(176f, 587f, 181f, 582f)
                lineTo(372f, 391f)
                quadTo(381f, 382f, 393.5f, 382f)
                quadTo(406f, 382f, 415f, 391f)
                quadTo(424f, 400f, 424f, 412.5f)
                quadTo(424f, 425f, 415f, 434f)
                lineTo(274f, 575f)
                lineTo(700f, 575f)
                lineTo(700f, 190f)
                quadTo(700f, 177f, 708.5f, 168.5f)
                quadTo(717f, 160f, 730f, 160f)
                quadTo(743f, 160f, 751.5f, 168.5f)
                quadTo(760f, 177f, 760f, 190f)
                lineTo(760f, 575f)
                quadTo(760f, 600f, 742.5f, 617.5f)
                quadTo(725f, 635f, 700f, 635f)
                lineTo(275f, 635f)
                close()
            }
        }.build()
        return _SubdirectoryArrowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _SubdirectoryArrowLeft: ImageVector? = null
