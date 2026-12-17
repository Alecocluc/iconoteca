package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BeachAccess: ImageVector
    get() {
        if (_BeachAccess != null) {
            return _BeachAccess!!
        }
        _BeachAccess = ImageVector.Builder(
            name = "BeachAccess",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(795f, 832f)
                lineTo(532f, 569f)
                lineTo(578f, 523f)
                lineTo(841f, 786f)
                lineTo(795f, 832f)
                close()
                moveTo(225f, 786f)
                quadTo(137f, 689f, 123f, 563f)
                quadTo(109f, 437f, 166f, 327f)
                quadTo(168f, 360f, 180.5f, 400.5f)
                quadTo(193f, 441f, 216f, 485f)
                quadTo(239f, 529f, 271f, 576f)
                quadTo(303f, 623f, 343f, 668f)
                lineTo(225f, 786f)
                close()
                moveTo(384f, 627f)
                quadTo(335f, 577f, 299f, 520.5f)
                quadTo(263f, 464f, 244.5f, 411.5f)
                quadTo(226f, 359f, 226f, 315f)
                quadTo(226f, 271f, 248f, 247f)
                quadTo(272f, 221f, 317.5f, 220f)
                quadTo(363f, 219f, 418f, 237f)
                quadTo(473f, 255f, 531f, 290.5f)
                quadTo(589f, 326f, 636f, 375f)
                lineTo(384f, 627f)
                close()
                moveTo(677f, 334f)
                quadTo(633f, 294f, 586.5f, 262f)
                quadTo(540f, 230f, 494.5f, 207.5f)
                quadTo(449f, 185f, 407f, 173f)
                quadTo(365f, 161f, 331f, 160f)
                quadTo(442f, 100f, 570f, 114f)
                quadTo(698f, 128f, 795f, 216f)
                lineTo(677f, 334f)
                close()
            }
        }.build()
        return _BeachAccess!!
    }

@Suppress("ObjectPropertyName")
private var _BeachAccess: ImageVector? = null
