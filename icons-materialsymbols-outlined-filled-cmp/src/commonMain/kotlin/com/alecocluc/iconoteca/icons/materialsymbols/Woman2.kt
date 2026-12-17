package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Woman2: ImageVector
    get() {
        if (_Woman2 != null) {
            return _Woman2!!
        }
        _Woman2 = ImageVector.Builder(
            name = "Woman2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(428f, 880f)
                lineTo(428f, 660f)
                lineTo(300f, 660f)
                lineTo(402f, 332f)
                quadTo(410f, 307f, 432f, 293.5f)
                quadTo(454f, 280f, 480f, 280f)
                quadTo(506f, 280f, 528f, 293.5f)
                quadTo(550f, 307f, 558f, 332f)
                lineTo(660f, 660f)
                lineTo(532f, 660f)
                lineTo(532f, 880f)
                lineTo(428f, 880f)
                close()
                moveTo(480.08f, 226f)
                quadTo(450f, 226f, 428.5f, 204.58f)
                quadTo(407f, 183.16f, 407f, 153.08f)
                quadTo(407f, 123f, 428.42f, 101.5f)
                quadTo(449.84f, 80f, 479.92f, 80f)
                quadTo(510f, 80f, 531.5f, 101.42f)
                quadTo(553f, 122.84f, 553f, 152.92f)
                quadTo(553f, 183f, 531.58f, 204.5f)
                quadTo(510.16f, 226f, 480.08f, 226f)
                close()
            }
        }.build()
        return _Woman2!!
    }

@Suppress("ObjectPropertyName")
private var _Woman2: ImageVector? = null
