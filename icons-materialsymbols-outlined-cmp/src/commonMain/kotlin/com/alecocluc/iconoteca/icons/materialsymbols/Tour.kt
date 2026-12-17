package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Tour: ImageVector
    get() {
        if (_Tour != null) {
            return _Tour!!
        }
        _Tour = ImageVector.Builder(
            name = "Tour",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 880f)
                lineTo(200f, 80f)
                lineTo(260f, 80f)
                lineTo(260f, 164f)
                lineTo(840f, 164f)
                lineTo(759f, 357f)
                lineTo(840f, 550f)
                lineTo(260f, 550f)
                lineTo(260f, 880f)
                lineTo(200f, 880f)
                close()
                moveTo(260f, 224f)
                lineTo(260f, 490f)
                lineTo(260f, 224f)
                close()
                moveTo(552f, 407.79f)
                quadTo(573f, 386.58f, 573f, 356.79f)
                quadTo(573f, 327f, 551.79f, 306f)
                quadTo(530.58f, 285f, 500.79f, 285f)
                quadTo(471f, 285f, 450f, 306.21f)
                quadTo(429f, 327.42f, 429f, 357.21f)
                quadTo(429f, 387f, 450.21f, 408f)
                quadTo(471.42f, 429f, 501.21f, 429f)
                quadTo(531f, 429f, 552f, 407.79f)
                close()
                moveTo(260f, 490f)
                lineTo(751f, 490f)
                lineTo(696f, 357f)
                lineTo(751f, 224f)
                lineTo(260f, 224f)
                lineTo(260f, 490f)
                close()
            }
        }.build()
        return _Tour!!
    }

@Suppress("ObjectPropertyName")
private var _Tour: ImageVector? = null
