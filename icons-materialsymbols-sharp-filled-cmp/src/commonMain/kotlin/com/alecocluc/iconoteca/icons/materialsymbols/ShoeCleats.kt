package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ShoeCleats: ImageVector
    get() {
        if (_ShoeCleats != null) {
            return _ShoeCleats!!
        }
        _ShoeCleats = ImageVector.Builder(
            name = "ShoeCleats",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 871f)
                quadTo(193f, 871f, 165f, 860f)
                quadTo(137f, 849f, 115f, 826f)
                lineTo(108f, 819f)
                quadTo(101f, 813f, 99.5f, 804f)
                quadTo(98f, 795f, 101f, 787f)
                lineTo(164f, 628f)
                lineTo(270f, 666f)
                lineTo(290f, 610f)
                lineTo(186f, 572f)
                lineTo(203f, 528f)
                lineTo(313f, 567f)
                lineTo(332f, 511f)
                lineTo(225f, 472f)
                lineTo(242f, 428f)
                lineTo(355f, 470f)
                lineTo(375f, 412f)
                lineTo(264f, 372f)
                lineTo(310f, 255f)
                lineTo(409f, 273f)
                quadTo(428f, 277f, 446f, 270.5f)
                quadTo(464f, 264f, 478f, 250f)
                quadTo(492f, 235f, 498f, 215f)
                quadTo(504f, 195f, 498f, 175f)
                lineTo(483f, 132f)
                lineTo(583f, 29f)
                lineTo(847f, 298f)
                lineTo(795f, 352f)
                lineTo(833f, 391f)
                lineTo(789f, 433f)
                lineTo(752f, 395f)
                lineTo(710f, 437f)
                lineTo(747f, 476f)
                lineTo(705f, 518f)
                lineTo(668f, 480f)
                lineTo(542f, 608f)
                lineTo(578f, 645f)
                lineTo(534f, 687f)
                lineTo(500f, 651f)
                lineTo(458f, 694f)
                lineTo(492f, 730f)
                lineTo(450f, 772f)
                lineTo(416f, 737f)
                lineTo(374f, 779f)
                lineTo(407f, 814f)
                lineTo(365f, 856f)
                lineTo(331f, 822f)
                lineTo(325f, 829f)
                quadTo(303f, 850f, 277f, 860.5f)
                quadTo(251f, 871f, 222f, 871f)
                close()
            }
        }.build()
        return _ShoeCleats!!
    }

@Suppress("ObjectPropertyName")
private var _ShoeCleats: ImageVector? = null
