package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SwitchAccount: ImageVector
    get() {
        if (_SwitchAccount != null) {
            return _SwitchAccount!!
        }
        _SwitchAccount = ImageVector.Builder(
            name = "SwitchAccount",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(623.5f, 445.62f)
                quadTo(658f, 411.24f, 658f, 362.12f)
                quadTo(658f, 313f, 623.62f, 278.5f)
                quadTo(589.24f, 244f, 540.12f, 244f)
                quadTo(491f, 244f, 456.5f, 278.38f)
                quadTo(422f, 312.76f, 422f, 361.88f)
                quadTo(422f, 411f, 456.38f, 445.5f)
                quadTo(490.76f, 480f, 539.88f, 480f)
                quadTo(589f, 480f, 623.5f, 445.62f)
                close()
                moveTo(260f, 760f)
                quadTo(235.25f, 760f, 217.63f, 742.37f)
                quadTo(200f, 724.75f, 200f, 700f)
                lineTo(200f, 140f)
                quadTo(200f, 115.25f, 217.63f, 97.62f)
                quadTo(235.25f, 80f, 260f, 80f)
                lineTo(820f, 80f)
                quadTo(844.75f, 80f, 862.38f, 97.62f)
                quadTo(880f, 115.25f, 880f, 140f)
                lineTo(880f, 700f)
                quadTo(880f, 724.75f, 862.38f, 742.37f)
                quadTo(844.75f, 760f, 820f, 760f)
                lineTo(260f, 760f)
                close()
                moveTo(140f, 880f)
                quadTo(115.25f, 880f, 97.63f, 862.37f)
                quadTo(80f, 844.75f, 80f, 820f)
                lineTo(80f, 280f)
                quadTo(80f, 267.25f, 88.68f, 258.62f)
                quadTo(97.35f, 250f, 110.18f, 250f)
                quadTo(123f, 250f, 131.5f, 258.62f)
                quadTo(140f, 267.25f, 140f, 280f)
                lineTo(140f, 820f)
                lineTo(680f, 820f)
                quadTo(692.75f, 820f, 701.38f, 828.68f)
                quadTo(710f, 837.35f, 710f, 850.18f)
                quadTo(710f, 863f, 701.38f, 871.5f)
                quadTo(692.75f, 880f, 680f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(260f, 700f)
                lineTo(820f, 700f)
                quadTo(769f, 635f, 696f, 597.5f)
                quadTo(623f, 560f, 540f, 560f)
                quadTo(457f, 560f, 384f, 597.5f)
                quadTo(311f, 635f, 260f, 700f)
                close()
            }
        }.build()
        return _SwitchAccount!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchAccount: ImageVector? = null
