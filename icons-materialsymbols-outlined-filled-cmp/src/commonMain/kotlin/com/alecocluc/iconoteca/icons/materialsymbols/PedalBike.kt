package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PedalBike: ImageVector
    get() {
        if (_PedalBike != null) {
            return _PedalBike!!
        }
        _PedalBike = ImageVector.Builder(
            name = "PedalBike",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(194f, 800f)
                quadTo(113f, 800f, 56.5f, 743f)
                quadTo(0f, 686f, 0f, 605f)
                quadTo(0f, 524f, 57f, 467.5f)
                quadTo(114f, 411f, 195f, 411f)
                quadTo(266f, 411f, 319.5f, 456.5f)
                quadTo(373f, 502f, 384f, 572f)
                lineTo(435f, 572f)
                lineTo(353f, 340f)
                lineTo(280f, 340f)
                lineTo(280f, 280f)
                lineTo(468f, 280f)
                lineTo(468f, 340f)
                lineTo(416f, 340f)
                lineTo(442f, 411f)
                lineTo(664f, 411f)
                lineTo(593f, 220f)
                lineTo(488f, 220f)
                lineTo(488f, 160f)
                lineTo(587f, 160f)
                quadTo(611f, 160f, 627.5f, 171f)
                quadTo(644f, 182f, 652f, 204f)
                lineTo(728f, 411f)
                lineTo(766f, 411f)
                quadTo(847f, 411f, 903.5f, 467f)
                quadTo(960f, 523f, 960f, 603f)
                quadTo(960f, 684f, 903.5f, 742f)
                quadTo(847f, 800f, 766f, 800f)
                quadTo(694f, 800f, 640f, 752f)
                quadTo(586f, 704f, 574f, 632f)
                lineTo(384f, 632f)
                quadTo(373f, 704f, 319.5f, 752f)
                quadTo(266f, 800f, 194f, 800f)
                close()
                moveTo(206f, 632f)
                lineTo(325f, 632f)
                lineTo(325f, 572f)
                lineTo(206f, 572f)
                lineTo(206f, 632f)
                close()
                moveTo(499f, 572f)
                lineTo(575f, 572f)
                quadTo(579f, 549f, 590.5f, 521f)
                quadTo(602f, 493f, 622f, 471f)
                lineTo(463f, 471f)
                lineTo(499f, 572f)
                close()
                moveTo(733f, 603f)
                lineTo(789f, 584f)
                lineTo(750f, 471f)
                lineTo(690f, 491f)
                lineTo(733f, 603f)
                close()
            }
        }.build()
        return _PedalBike!!
    }

@Suppress("ObjectPropertyName")
private var _PedalBike: ImageVector? = null
