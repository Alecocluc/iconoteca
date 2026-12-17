package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PedalBike: ImageVector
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
                lineTo(310f, 340f)
                quadTo(297f, 340f, 288.5f, 331.5f)
                quadTo(280f, 323f, 280f, 310f)
                quadTo(280f, 297f, 288.5f, 288.5f)
                quadTo(297f, 280f, 310f, 280f)
                lineTo(438f, 280f)
                quadTo(451f, 280f, 459.5f, 288.5f)
                quadTo(468f, 297f, 468f, 310f)
                quadTo(468f, 323f, 459.5f, 331.5f)
                quadTo(451f, 340f, 438f, 340f)
                lineTo(416f, 340f)
                lineTo(442f, 411f)
                lineTo(664f, 411f)
                lineTo(593f, 220f)
                lineTo(518f, 220f)
                quadTo(505f, 220f, 496.5f, 211.5f)
                quadTo(488f, 203f, 488f, 190f)
                quadTo(488f, 177f, 496.5f, 168.5f)
                quadTo(505f, 160f, 518f, 160f)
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
                moveTo(325f, 632f)
                lineTo(325f, 572f)
                lineTo(236f, 572f)
                quadTo(223f, 572f, 214.5f, 580.5f)
                quadTo(206f, 589f, 206f, 602f)
                quadTo(206f, 615f, 214.5f, 623.5f)
                quadTo(223f, 632f, 236f, 632f)
                lineTo(325f, 632f)
                close()
                moveTo(499f, 572f)
                lineTo(575f, 572f)
                quadTo(579f, 549f, 590.5f, 521f)
                quadTo(602f, 493f, 622f, 471f)
                lineTo(463f, 471f)
                lineTo(499f, 572f)
                close()
                moveTo(690f, 491f)
                lineTo(723f, 577f)
                quadTo(728f, 588f, 738.5f, 593f)
                quadTo(749f, 598f, 761f, 594f)
                quadTo(773f, 590f, 778f, 578.5f)
                quadTo(783f, 567f, 779f, 556f)
                lineTo(750f, 471f)
                lineTo(690f, 491f)
                close()
            }
        }.build()
        return _PedalBike!!
    }

@Suppress("ObjectPropertyName")
private var _PedalBike: ImageVector? = null
