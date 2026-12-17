package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Tour: ImageVector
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
                moveTo(260f, 550f)
                lineTo(260f, 850f)
                quadTo(260f, 862.75f, 251.32f, 871.37f)
                quadTo(242.65f, 880f, 229.82f, 880f)
                quadTo(217f, 880f, 208.5f, 871.37f)
                quadTo(200f, 862.75f, 200f, 850f)
                lineTo(200f, 110f)
                quadTo(200f, 97.25f, 208.68f, 88.62f)
                quadTo(217.35f, 80f, 230.18f, 80f)
                quadTo(243f, 80f, 251.5f, 88.62f)
                quadTo(260f, 97.25f, 260f, 110f)
                lineTo(260f, 164f)
                lineTo(795f, 164f)
                quadTo(810.87f, 164f, 819.93f, 177.5f)
                quadTo(829f, 191f, 823f, 206f)
                lineTo(759f, 357f)
                lineTo(823f, 508f)
                quadTo(829f, 523f, 819.93f, 536.5f)
                quadTo(810.87f, 550f, 795f, 550f)
                lineTo(260f, 550f)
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
