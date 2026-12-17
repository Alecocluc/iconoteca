package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FlagCheck: ImageVector
    get() {
        if (_FlagCheck != null) {
            return _FlagCheck!!
        }
        _FlagCheck = ImageVector.Builder(
            name = "FlagCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208.5f, 831.5f)
                quadTo(200f, 823f, 200f, 810f)
                lineTo(200f, 190f)
                quadTo(200f, 177f, 208.5f, 168.5f)
                quadTo(217f, 160f, 230f, 160f)
                lineTo(447f, 160f)
                quadTo(461f, 160f, 469.5f, 171f)
                quadTo(478f, 182f, 475f, 196f)
                quadTo(473f, 207f, 472f, 217f)
                quadTo(471f, 227f, 471f, 238f)
                quadTo(471f, 344f, 545f, 418.5f)
                quadTo(619f, 493f, 725f, 493f)
                quadTo(735f, 493f, 745f, 492.5f)
                quadTo(755f, 492f, 765f, 490f)
                quadTo(779f, 488f, 789.5f, 496f)
                quadTo(800f, 504f, 800f, 518f)
                lineTo(800f, 586f)
                quadTo(800f, 599f, 791.5f, 607.5f)
                quadTo(783f, 616f, 770f, 616f)
                lineTo(568f, 616f)
                quadTo(557f, 616f, 549f, 610f)
                quadTo(541f, 604f, 539f, 593f)
                lineTo(525f, 531f)
                lineTo(260f, 531f)
                lineTo(260f, 810f)
                quadTo(260f, 822f, 251.5f, 831f)
                quadTo(243f, 840f, 230f, 840f)
                quadTo(217f, 840f, 208.5f, 831.5f)
                close()
                moveTo(862.5f, 101.5f)
                quadTo(919f, 158f, 919f, 239f)
                quadTo(919f, 320f, 862.5f, 376.5f)
                quadTo(806f, 433f, 725f, 433f)
                quadTo(644f, 433f, 587.5f, 376.5f)
                quadTo(531f, 320f, 531f, 239f)
                quadTo(531f, 158f, 587.5f, 101.5f)
                quadTo(644f, 45f, 725f, 45f)
                quadTo(806f, 45f, 862.5f, 101.5f)
                close()
                moveTo(698f, 268f)
                lineTo(653f, 223f)
                quadTo(647f, 217f, 639f, 217f)
                quadTo(631f, 217f, 625f, 223f)
                quadTo(619f, 229f, 619f, 237f)
                quadTo(619f, 245f, 625f, 251f)
                lineTo(677f, 303f)
                quadTo(686f, 312f, 698f, 312f)
                quadTo(710f, 312f, 719f, 303f)
                lineTo(825f, 196f)
                quadTo(831f, 190f, 831f, 182f)
                quadTo(831f, 174f, 825f, 168f)
                quadTo(819f, 162f, 811f, 162f)
                quadTo(803f, 162f, 797f, 168f)
                lineTo(698f, 268f)
                close()
            }
        }.build()
        return _FlagCheck!!
    }

@Suppress("ObjectPropertyName")
private var _FlagCheck: ImageVector? = null
