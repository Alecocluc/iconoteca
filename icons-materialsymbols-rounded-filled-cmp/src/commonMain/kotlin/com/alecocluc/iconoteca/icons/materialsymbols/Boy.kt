package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Boy: ImageVector
    get() {
        if (_Boy != null) {
            return _Boy!!
        }
        _Boy = ImageVector.Builder(
            name = "Boy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(437.5f, 262.4f)
                quadTo(420f, 244.8f, 420f, 219.9f)
                quadTo(420f, 195f, 437.6f, 177.5f)
                quadTo(455.2f, 160f, 480.1f, 160f)
                quadTo(505f, 160f, 522.5f, 177.6f)
                quadTo(540f, 195.2f, 540f, 220.1f)
                quadTo(540f, 245f, 522.4f, 262.5f)
                quadTo(504.8f, 280f, 479.9f, 280f)
                quadTo(455f, 280f, 437.5f, 262.4f)
                close()
                moveTo(420f, 770f)
                lineTo(420f, 600f)
                lineTo(410f, 600f)
                quadTo(397.25f, 600f, 388.63f, 591.37f)
                quadTo(380f, 582.75f, 380f, 570f)
                lineTo(380f, 400f)
                quadTo(380f, 375.25f, 397.63f, 357.62f)
                quadTo(415.25f, 340f, 440f, 340f)
                lineTo(520f, 340f)
                quadTo(544.75f, 340f, 562.38f, 357.62f)
                quadTo(580f, 375.25f, 580f, 400f)
                lineTo(580f, 570f)
                quadTo(580f, 582.75f, 571.38f, 591.37f)
                quadTo(562.75f, 600f, 550f, 600f)
                lineTo(540f, 600f)
                lineTo(540f, 770f)
                quadTo(540f, 782.75f, 531.35f, 791.37f)
                quadTo(522.71f, 800f, 509.93f, 800f)
                lineTo(449.78f, 800f)
                quadTo(437f, 800f, 428.5f, 791.37f)
                quadTo(420f, 782.75f, 420f, 770f)
                close()
            }
        }.build()
        return _Boy!!
    }

@Suppress("ObjectPropertyName")
private var _Boy: ImageVector? = null
