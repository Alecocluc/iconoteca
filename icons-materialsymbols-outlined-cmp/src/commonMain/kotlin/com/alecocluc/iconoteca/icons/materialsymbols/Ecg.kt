package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Ecg: ImageVector
    get() {
        if (_Ecg != null) {
            return _Ecg!!
        }
        _Ecg = ImageVector.Builder(
            name = "Ecg",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 480f)
                close()
                moveTo(80f, 390f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 480f)
                lineTo(820f, 480f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 390f)
                lineTo(80f, 390f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 570f)
                lineTo(140f, 570f)
                lineTo(140f, 740f)
                lineTo(439f, 740f)
                lineTo(439f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(720f, 900f)
                lineTo(639f, 831f)
                quadTo(567f, 769f, 543.5f, 737.5f)
                quadTo(520f, 706f, 520f, 670f)
                quadTo(520f, 625f, 552f, 592.5f)
                quadTo(584f, 560f, 630f, 560f)
                quadTo(656f, 560f, 679.5f, 572f)
                quadTo(703f, 584f, 720f, 607f)
                quadTo(736f, 584f, 759.5f, 572f)
                quadTo(783f, 560f, 810f, 560f)
                quadTo(855f, 560f, 887.5f, 592.5f)
                quadTo(920f, 625f, 920f, 670f)
                quadTo(920f, 706f, 895.5f, 738.5f)
                quadTo(871f, 771f, 793f, 837f)
                lineTo(720f, 900f)
                close()
                moveTo(720f, 821f)
                lineTo(752f, 793f)
                quadTo(818f, 737f, 839f, 713.5f)
                quadTo(860f, 690f, 860f, 670f)
                quadTo(860f, 650f, 845f, 635f)
                quadTo(830f, 620f, 810f, 620f)
                quadTo(797.81f, 620f, 787.9f, 625f)
                quadTo(778f, 630f, 767f, 641f)
                lineTo(720f, 685f)
                lineTo(672f, 641f)
                quadTo(661f, 630f, 650.92f, 625f)
                quadTo(640.85f, 620f, 630f, 620f)
                quadTo(609f, 620f, 594.5f, 635f)
                quadTo(580f, 650f, 580f, 670f)
                quadTo(580f, 690f, 607.5f, 721f)
                quadTo(635f, 752f, 686f, 793f)
                lineTo(720f, 821f)
                close()
                moveTo(279.94f, 670f)
                quadTo(271f, 670f, 264f, 666f)
                quadTo(257f, 662f, 252f, 654f)
                lineTo(181f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(200f, 450f)
                quadTo(208.17f, 450f, 215.23f, 454.64f)
                quadTo(222.29f, 459.27f, 226f, 467f)
                lineTo(280f, 573f)
                lineTo(413f, 307f)
                quadTo(417f, 299f, 424.38f, 295.5f)
                quadTo(431.76f, 292f, 439.88f, 292f)
                quadTo(448f, 292f, 455.5f, 295.5f)
                quadTo(463f, 299f, 467f, 307f)
                lineTo(538f, 450f)
                lineTo(670f, 450f)
                lineTo(670f, 510f)
                lineTo(520f, 510f)
                quadTo(511f, 510f, 503.88f, 506f)
                quadTo(496.75f, 502f, 493f, 494f)
                lineTo(439f, 388f)
                lineTo(306f, 654f)
                quadTo(302.28f, 662f, 295.2f, 666f)
                quadTo(288.13f, 670f, 279.94f, 670f)
                close()
                moveTo(720f, 720f)
                close()
            }
        }.build()
        return _Ecg!!
    }

@Suppress("ObjectPropertyName")
private var _Ecg: ImageVector? = null
