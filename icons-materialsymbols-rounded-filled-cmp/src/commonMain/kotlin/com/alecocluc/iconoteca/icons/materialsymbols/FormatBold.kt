package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FormatBold: ImageVector
    get() {
        if (_FormatBold != null) {
            return _FormatBold!!
        }
        _FormatBold = ImageVector.Builder(
            name = "FormatBold",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(335f, 760f)
                quadTo(310f, 760f, 292.5f, 742.5f)
                quadTo(275f, 725f, 275f, 700f)
                lineTo(275f, 260f)
                quadTo(275f, 235f, 292.5f, 217.5f)
                quadTo(310f, 200f, 335f, 200f)
                lineTo(503f, 200f)
                quadTo(569f, 200f, 617.5f, 242f)
                quadTo(666f, 284f, 666f, 348f)
                quadTo(666f, 386f, 645f, 418f)
                quadTo(624f, 450f, 589f, 467f)
                lineTo(589f, 473f)
                quadTo(632f, 487f, 658.5f, 523f)
                quadTo(685f, 559f, 685f, 604f)
                quadTo(685f, 672f, 632.5f, 716f)
                quadTo(580f, 760f, 510f, 760f)
                lineTo(335f, 760f)
                close()
                moveTo(361f, 684f)
                lineTo(505f, 684f)
                quadTo(543f, 684f, 571f, 659f)
                quadTo(599f, 634f, 599f, 596f)
                quadTo(599f, 559f, 571f, 534f)
                quadTo(543f, 509f, 505f, 509f)
                lineTo(361f, 509f)
                lineTo(361f, 684f)
                close()
                moveTo(361f, 437f)
                lineTo(497f, 437f)
                quadTo(532f, 437f, 557.5f, 414f)
                quadTo(583f, 391f, 583f, 356f)
                quadTo(583f, 321f, 557.5f, 297.5f)
                quadTo(532f, 274f, 497f, 274f)
                lineTo(361f, 274f)
                lineTo(361f, 437f)
                close()
            }
        }.build()
        return _FormatBold!!
    }

@Suppress("ObjectPropertyName")
private var _FormatBold: ImageVector? = null
