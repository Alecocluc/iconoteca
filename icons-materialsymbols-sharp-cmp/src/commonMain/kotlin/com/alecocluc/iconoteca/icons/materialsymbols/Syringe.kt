package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Syringe: ImageVector
    get() {
        if (_Syringe != null) {
            return _Syringe!!
        }
        _Syringe = ImageVector.Builder(
            name = "Syringe",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(171f, 261f)
                lineTo(129f, 220f)
                lineTo(265f, 82f)
                lineTo(306f, 126f)
                lineTo(260f, 173f)
                lineTo(317f, 230f)
                lineTo(465f, 83f)
                lineTo(506f, 124f)
                lineTo(452f, 180f)
                lineTo(834f, 560f)
                lineTo(741f, 653f)
                lineTo(913f, 825f)
                lineTo(829f, 825f)
                lineTo(699f, 695f)
                lineTo(606f, 788f)
                lineTo(226f, 406f)
                lineTo(171f, 461f)
                lineTo(129f, 418f)
                lineTo(275f, 272f)
                lineTo(218f, 214f)
                lineTo(171f, 261f)
                close()
                moveTo(267f, 364f)
                lineTo(606f, 703f)
                lineTo(748f, 561f)
                lineTo(663f, 476f)
                lineTo(573f, 568f)
                lineTo(531f, 525f)
                lineTo(622f, 434f)
                lineTo(537f, 349f)
                lineTo(446f, 440f)
                lineTo(404f, 399f)
                lineTo(494f, 307f)
                lineTo(409f, 222f)
                lineTo(267f, 364f)
                close()
                moveTo(260f, 357f)
                lineTo(402f, 215f)
                lineTo(260f, 357f)
                close()
            }
        }.build()
        return _Syringe!!
    }

@Suppress("ObjectPropertyName")
private var _Syringe: ImageVector? = null
