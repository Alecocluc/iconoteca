package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PinEnd: ImageVector
    get() {
        if (_PinEnd != null) {
            return _PinEnd!!
        }
        _PinEnd = ImageVector.Builder(
            name = "PinEnd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 490f)
                quadTo(880f, 502.75f, 871.32f, 511.37f)
                quadTo(862.65f, 520f, 849.82f, 520f)
                quadTo(837f, 520f, 828.5f, 511.37f)
                quadTo(820f, 502.75f, 820f, 490f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(570f, 740f)
                quadTo(582.75f, 740f, 591.38f, 748.68f)
                quadTo(600f, 757.35f, 600f, 770.18f)
                quadTo(600f, 783f, 591.38f, 791.5f)
                quadTo(582.75f, 800f, 570f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(462f, 380f)
                lineTo(586f, 504f)
                quadTo(595f, 513f, 595f, 525.16f)
                quadTo(595f, 537.32f, 586.39f, 546.16f)
                quadTo(577f, 555f, 564.53f, 555f)
                quadTo(552.07f, 555f, 543f, 546f)
                lineTo(420f, 423f)
                lineTo(420f, 496f)
                quadTo(420f, 508.75f, 411.32f, 517.37f)
                quadTo(402.65f, 526f, 389.82f, 526f)
                quadTo(377f, 526f, 368.5f, 517.37f)
                quadTo(360f, 508.75f, 360f, 496f)
                lineTo(360f, 350f)
                quadTo(360f, 337.25f, 368.63f, 328.62f)
                quadTo(377.25f, 320f, 390f, 320f)
                lineTo(536f, 320f)
                quadTo(548.75f, 320f, 557.38f, 328.68f)
                quadTo(566f, 337.35f, 566f, 350.18f)
                quadTo(566f, 363f, 557.38f, 371.5f)
                quadTo(548.75f, 380f, 536f, 380f)
                lineTo(462f, 380f)
                close()
                moveTo(770f, 800f)
                quadTo(725f, 800f, 692.5f, 767.5f)
                quadTo(660f, 735f, 660f, 689.5f)
                quadTo(660f, 644f, 692.5f, 612f)
                quadTo(725f, 580f, 770.5f, 580f)
                quadTo(816f, 580f, 848f, 612.08f)
                quadTo(880f, 644.17f, 880f, 690f)
                quadTo(880f, 735f, 847.92f, 767.5f)
                quadTo(815.83f, 800f, 770f, 800f)
                close()
            }
        }.build()
        return _PinEnd!!
    }

@Suppress("ObjectPropertyName")
private var _PinEnd: ImageVector? = null
