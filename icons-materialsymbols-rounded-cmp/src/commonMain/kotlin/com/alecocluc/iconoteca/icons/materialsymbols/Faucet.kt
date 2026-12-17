package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Faucet: ImageVector
    get() {
        if (_Faucet != null) {
            return _Faucet!!
        }
        _Faucet = ImageVector.Builder(
            name = "Faucet",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 530f)
                lineTo(280f, 530f)
                lineTo(280f, 460f)
                lineTo(190f, 460f)
                quadTo(177.25f, 460f, 168.63f, 451.32f)
                quadTo(160f, 442.65f, 160f, 429.82f)
                quadTo(160f, 417f, 168.63f, 408.5f)
                quadTo(177.25f, 400f, 190f, 400f)
                lineTo(280f, 400f)
                quadTo(304.75f, 400f, 322.38f, 417.62f)
                quadTo(340f, 435.25f, 340f, 460f)
                lineTo(340f, 530f)
                lineTo(450f, 530f)
                lineTo(450f, 234f)
                quadTo(450f, 170f, 495.5f, 125f)
                quadTo(541f, 80f, 605f, 80f)
                quadTo(649f, 80f, 685f, 102.5f)
                quadTo(721f, 125f, 741f, 164f)
                lineTo(769f, 221f)
                quadTo(775f, 232f, 770.5f, 244.5f)
                quadTo(766f, 257f, 755f, 262f)
                quadTo(744f, 267f, 731.5f, 263f)
                quadTo(719f, 259f, 714f, 248f)
                lineTo(687f, 192f)
                quadTo(675f, 169f, 652.55f, 154.5f)
                quadTo(630.1f, 140f, 604.29f, 140f)
                quadTo(565f, 140f, 537.5f, 167.42f)
                quadTo(510f, 194.83f, 510f, 234f)
                lineTo(510f, 530f)
                lineTo(620f, 530f)
                lineTo(620f, 460f)
                quadTo(620f, 435.25f, 637.63f, 417.62f)
                quadTo(655.25f, 400f, 680f, 400f)
                lineTo(770f, 400f)
                quadTo(782.75f, 400f, 791.38f, 408.68f)
                quadTo(800f, 417.35f, 800f, 430.18f)
                quadTo(800f, 443f, 791.38f, 451.5f)
                quadTo(782.75f, 460f, 770f, 460f)
                lineTo(680f, 460f)
                lineTo(680f, 530f)
                lineTo(850f, 530f)
                quadTo(862.75f, 530f, 871.38f, 538.68f)
                quadTo(880f, 547.35f, 880f, 560.18f)
                quadTo(880f, 573f, 871.38f, 581.5f)
                quadTo(862.75f, 590f, 850f, 590f)
                lineTo(110f, 590f)
                quadTo(97.25f, 590f, 88.63f, 581.32f)
                quadTo(80f, 572.65f, 80f, 559.82f)
                quadTo(80f, 547f, 88.63f, 538.5f)
                quadTo(97.25f, 530f, 110f, 530f)
                close()
                moveTo(220f, 840f)
                quadTo(195.25f, 840f, 177.63f, 822.37f)
                quadTo(160f, 804.75f, 160f, 780f)
                lineTo(160f, 590f)
                lineTo(220f, 590f)
                lineTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 590f)
                lineTo(800f, 590f)
                lineTo(800f, 770f)
                quadTo(800f, 798.87f, 779.44f, 819.44f)
                quadTo(758.88f, 840f, 730f, 840f)
                lineTo(220f, 840f)
                close()
            }
        }.build()
        return _Faucet!!
    }

@Suppress("ObjectPropertyName")
private var _Faucet: ImageVector? = null
