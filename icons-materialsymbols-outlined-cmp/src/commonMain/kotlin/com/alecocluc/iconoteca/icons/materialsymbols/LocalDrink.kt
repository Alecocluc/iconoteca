package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LocalDrink: ImageVector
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
                lineTo(120f, 80f)
                lineTo(840f, 80f)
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
                quadTo(588f, 614f, 559.5f, 561f)
                quadTo(531f, 508f, 480f, 460f)
                quadTo(429f, 508f, 400.5f, 561f)
                quadTo(372f, 614f, 372f, 661f)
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
