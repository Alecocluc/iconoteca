package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.KeyboardCapslock: ImageVector
    get() {
        if (_KeyboardCapslock != null) {
            return _KeyboardCapslock!!
        }
        _KeyboardCapslock = ImageVector.Builder(
            name = "KeyboardCapslock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(270f, 720f)
                quadTo(257f, 720f, 248.5f, 711.5f)
                quadTo(240f, 703f, 240f, 690f)
                quadTo(240f, 677f, 248.5f, 668.5f)
                quadTo(257f, 660f, 270f, 660f)
                lineTo(690f, 660f)
                quadTo(703f, 660f, 711.5f, 668.5f)
                quadTo(720f, 677f, 720f, 690f)
                quadTo(720f, 703f, 711.5f, 711.5f)
                quadTo(703f, 720f, 690f, 720f)
                lineTo(270f, 720f)
                close()
                moveTo(480f, 310f)
                lineTo(313f, 477f)
                quadTo(304f, 486f, 292f, 485.5f)
                quadTo(280f, 485f, 271f, 476f)
                quadTo(262f, 467f, 262f, 454.5f)
                quadTo(262f, 442f, 271f, 433f)
                lineTo(459f, 245f)
                quadTo(468f, 236f, 480f, 236f)
                quadTo(492f, 236f, 501f, 245f)
                lineTo(694f, 438f)
                quadTo(703f, 447f, 703f, 459f)
                quadTo(703f, 471f, 694f, 480f)
                quadTo(685f, 489f, 672.5f, 489f)
                quadTo(660f, 489f, 651f, 480f)
                lineTo(480f, 310f)
                close()
            }
        }.build()
        return _KeyboardCapslock!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardCapslock: ImageVector? = null
