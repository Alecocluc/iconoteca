package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FlagCheck: ImageVector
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
                moveTo(200f, 840f)
                lineTo(200f, 160f)
                lineTo(484f, 160f)
                quadTo(477f, 180f, 474f, 199.5f)
                quadTo(471f, 219f, 471f, 239f)
                quadTo(471f, 349f, 547f, 421f)
                quadTo(623f, 493f, 725f, 493f)
                quadTo(744f, 493f, 762.5f, 490.5f)
                quadTo(781f, 488f, 800f, 482f)
                lineTo(800f, 616f)
                lineTo(544f, 616f)
                lineTo(525f, 531f)
                lineTo(260f, 531f)
                lineTo(260f, 840f)
                lineTo(200f, 840f)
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
                moveTo(698f, 324f)
                lineTo(839f, 182f)
                lineTo(811f, 154f)
                lineTo(698f, 268f)
                lineTo(639f, 208f)
                lineTo(611f, 237f)
                lineTo(698f, 324f)
                close()
            }
        }.build()
        return _FlagCheck!!
    }

@Suppress("ObjectPropertyName")
private var _FlagCheck: ImageVector? = null
