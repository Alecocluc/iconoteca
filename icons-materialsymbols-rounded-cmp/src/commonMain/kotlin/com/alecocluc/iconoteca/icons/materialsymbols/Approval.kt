package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Approval: ImageVector
    get() {
        if (_Approval != null) {
            return _Approval!!
        }
        _Approval = ImageVector.Builder(
            name = "Approval",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(195.25f, 880f, 177.63f, 862.37f)
                quadTo(160f, 844.75f, 160f, 820f)
                lineTo(160f, 620f)
                quadTo(160f, 596f, 178f, 578f)
                quadTo(196f, 560f, 220f, 560f)
                lineTo(740f, 560f)
                quadTo(764f, 560f, 782f, 578f)
                quadTo(800f, 596f, 800f, 620f)
                lineTo(800f, 820f)
                quadTo(800f, 844.75f, 782.38f, 862.37f)
                quadTo(764.75f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(270f, 720f)
                lineTo(690f, 720f)
                quadTo(711.25f, 720f, 725.63f, 705.68f)
                quadTo(740f, 691.35f, 740f, 670.18f)
                quadTo(740f, 649f, 725.63f, 634.5f)
                quadTo(711.25f, 620f, 690f, 620f)
                lineTo(270f, 620f)
                quadTo(248.75f, 620f, 234.38f, 634.32f)
                quadTo(220f, 648.65f, 220f, 669.82f)
                quadTo(220f, 691f, 234.38f, 705.5f)
                quadTo(248.75f, 720f, 270f, 720f)
                close()
                moveTo(456f, 526f)
                lineTo(295f, 300f)
                quadTo(288f, 290f, 285.5f, 278.79f)
                quadTo(283f, 267.57f, 285f, 256f)
                quadTo(297f, 180f, 348f, 130f)
                quadTo(399f, 80f, 480f, 80f)
                quadTo(561f, 80f, 612f, 130f)
                quadTo(663f, 180f, 675f, 256f)
                quadTo(677f, 267.57f, 674.5f, 278.79f)
                quadTo(672f, 290f, 665f, 300f)
                lineTo(504f, 526f)
                quadTo(495.33f, 539f, 480.17f, 539f)
                quadTo(465f, 539f, 456f, 526f)
                close()
                moveTo(480f, 482f)
                lineTo(619f, 280f)
                quadTo(619f, 221.67f, 578.44f, 180.83f)
                quadTo(537.88f, 140f, 479.94f, 140f)
                quadTo(422f, 140f, 381.5f, 180.83f)
                quadTo(341f, 221.67f, 341f, 280f)
                lineTo(480f, 482f)
                close()
                moveTo(480f, 311f)
                close()
            }
        }.build()
        return _Approval!!
    }

@Suppress("ObjectPropertyName")
private var _Approval: ImageVector? = null
