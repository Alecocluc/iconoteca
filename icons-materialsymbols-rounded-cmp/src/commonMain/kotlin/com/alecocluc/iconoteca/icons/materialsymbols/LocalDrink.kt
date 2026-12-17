package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LocalDrink: ImageVector
    get() {
        if (_LocalDrink != null) {
            return _LocalDrink!!
        }
        _LocalDrink = ImageVector.Builder(
            name = "LocalDrink",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(262f, 880f)
                quadTo(239f, 880f, 221.5f, 865f)
                quadTo(204f, 850f, 202f, 827f)
                lineTo(128f, 154f)
                quadTo(125f, 124f, 145f, 102f)
                quadTo(165f, 80f, 195f, 80f)
                lineTo(765f, 80f)
                quadTo(795f, 80f, 815f, 102f)
                quadTo(835f, 124f, 832f, 154f)
                lineTo(758f, 827f)
                quadTo(756f, 850f, 738.5f, 865f)
                quadTo(721f, 880f, 698f, 880f)
                lineTo(262f, 880f)
                close()
                moveTo(214f, 380f)
                lineTo(262f, 820f)
                lineTo(698f, 820f)
                lineTo(746f, 380f)
                lineTo(214f, 380f)
                close()
                moveTo(207f, 320f)
                lineTo(753f, 320f)
                lineTo(773f, 140f)
                lineTo(187f, 140f)
                lineTo(207f, 320f)
                close()
                moveTo(446f, 693.5f)
                quadTo(432f, 680f, 432f, 661f)
                quadTo(432f, 637f, 444.5f, 608f)
                quadTo(457f, 579f, 480f, 549f)
                quadTo(503f, 579f, 515.5f, 608f)
                quadTo(528f, 637f, 528f, 661f)
                quadTo(528f, 680f, 514f, 693.5f)
                quadTo(500f, 707f, 480f, 707f)
                quadTo(460f, 707f, 446f, 693.5f)
                close()
                moveTo(556.5f, 736f)
                quadTo(588f, 705f, 588f, 661f)
                quadTo(588f, 610f, 561.5f, 564f)
                quadTo(535f, 518f, 502f, 483f)
                quadTo(497f, 478f, 491.5f, 476f)
                quadTo(486f, 474f, 480f, 474f)
                quadTo(474f, 474f, 468.5f, 476f)
                quadTo(463f, 478f, 458f, 483f)
                quadTo(425f, 518f, 398.5f, 564f)
                quadTo(372f, 610f, 372f, 661f)
                quadTo(372f, 705f, 403.5f, 736f)
                quadTo(435f, 767f, 480f, 767f)
                quadTo(525f, 767f, 556.5f, 736f)
                close()
                moveTo(214f, 820f)
                lineTo(746f, 820f)
                lineTo(214f, 820f)
                close()
            }
        }.build()
        return _LocalDrink!!
    }

@Suppress("ObjectPropertyName")
private var _LocalDrink: ImageVector? = null
