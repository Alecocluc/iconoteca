package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ChessBishop2: ImageVector
    get() {
        if (_ChessBishop2 != null) {
            return _ChessBishop2!!
        }
        _ChessBishop2 = ImageVector.Builder(
            name = "ChessBishop2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 749f)
                quadTo(194f, 697f, 177f, 622.5f)
                quadTo(160f, 548f, 160f, 482f)
                quadTo(160f, 363f, 245f, 282f)
                quadTo(330f, 201f, 421f, 151f)
                quadTo(415f, 143f, 412f, 133f)
                quadTo(409f, 123f, 409f, 112f)
                quadTo(409f, 83f, 430f, 62f)
                quadTo(451f, 41f, 480f, 41f)
                quadTo(509f, 41f, 530.5f, 62f)
                quadTo(552f, 83f, 552f, 112f)
                quadTo(552f, 123f, 548.5f, 132.5f)
                quadTo(545f, 142f, 540f, 151f)
                quadTo(633f, 203f, 716.5f, 281f)
                quadTo(800f, 359f, 800f, 482f)
                quadTo(800f, 548f, 783.5f, 623f)
                quadTo(767f, 698f, 728f, 749f)
                lineTo(232f, 749f)
                close()
                moveTo(211f, 880f)
                quadTo(190f, 880f, 175.5f, 865f)
                quadTo(161f, 850f, 161f, 829f)
                quadTo(161f, 808f, 176f, 793.5f)
                quadTo(191f, 779f, 212f, 779f)
                lineTo(750f, 779f)
                quadTo(771f, 779f, 785.5f, 793.5f)
                quadTo(800f, 808f, 800f, 829f)
                quadTo(800f, 850f, 785.5f, 865f)
                quadTo(771f, 880f, 750f, 880f)
                lineTo(211f, 880f)
                close()
                moveTo(450f, 589f)
                lineTo(510f, 589f)
                lineTo(510f, 507f)
                lineTo(593f, 507f)
                lineTo(593f, 447f)
                lineTo(510f, 447f)
                lineTo(510f, 365f)
                lineTo(450f, 365f)
                lineTo(450f, 447f)
                lineTo(368f, 447f)
                lineTo(368f, 507f)
                lineTo(450f, 507f)
                lineTo(450f, 589f)
                close()
            }
        }.build()
        return _ChessBishop2!!
    }

@Suppress("ObjectPropertyName")
private var _ChessBishop2: ImageVector? = null
