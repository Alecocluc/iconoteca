package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Girl: ImageVector
    get() {
        if (_Girl != null) {
            return _Girl!!
        }
        _Girl = ImageVector.Builder(
            name = "Girl",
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
                lineTo(420f, 620f)
                lineTo(391f, 620f)
                quadTo(375f, 620f, 366.5f, 607f)
                quadTo(358f, 594f, 363f, 580f)
                lineTo(434f, 372f)
                quadTo(439f, 358f, 451.63f, 349f)
                quadTo(464.25f, 340f, 480.13f, 340f)
                quadTo(496f, 340f, 508.5f, 349f)
                quadTo(521f, 358f, 526f, 372f)
                lineTo(597f, 580f)
                quadTo(602f, 594f, 593.5f, 607f)
                quadTo(585f, 620f, 569f, 620f)
                lineTo(540f, 620f)
                lineTo(540f, 770f)
                quadTo(540f, 782.75f, 531.35f, 791.37f)
                quadTo(522.71f, 800f, 509.93f, 800f)
                lineTo(449.78f, 800f)
                quadTo(437f, 800f, 428.5f, 791.37f)
                quadTo(420f, 782.75f, 420f, 770f)
                close()
            }
        }.build()
        return _Girl!!
    }

@Suppress("ObjectPropertyName")
private var _Girl: ImageVector? = null
