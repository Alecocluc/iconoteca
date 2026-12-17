package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Globe: ImageVector
    get() {
        if (_Globe != null) {
            return _Globe!!
        }
        _Globe = ImageVector.Builder(
            name = "Globe",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480.27f, 880f)
                quadTo(397.53f, 880f, 324.77f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635.16f)
                quadTo(80f, 562.32f, 80f, 479.5f)
                quadTo(80f, 396.68f, 111.5f, 323.84f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 324.84f, 111.5f)
                quadTo(397.68f, 80f, 480.5f, 80f)
                quadTo(563.32f, 80f, 636.16f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 479.73f)
                quadTo(880f, 562.47f, 848.5f, 635.23f)
                quadTo(817f, 708f, 763f, 762.32f)
                quadTo(709f, 816.63f, 636f, 848.32f)
                quadTo(563f, 880f, 480.27f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622.38f, 820f, 721.19f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                lineTo(820f, 467f)
                quadTo(814f, 493f, 792.59f, 510.5f)
                quadTo(771.19f, 528f, 742f, 528f)
                lineTo(662f, 528f)
                quadTo(629f, 528f, 605.5f, 504.5f)
                quadTo(582f, 481f, 582f, 448f)
                lineTo(582f, 408f)
                lineTo(422f, 408f)
                lineTo(422f, 328f)
                quadTo(422f, 295f, 445.5f, 271.5f)
                quadTo(469f, 248f, 502f, 248f)
                lineTo(542f, 248f)
                lineTo(542f, 226f)
                quadTo(542f, 210f, 555.5f, 186f)
                quadTo(569f, 162f, 586f, 157f)
                quadTo(561f, 149f, 534.64f, 144.5f)
                quadTo(508.29f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 238.81f)
                quadTo(140f, 337.62f, 140f, 480f)
                lineTo(290f, 480f)
                quadTo(356f, 480f, 403f, 527f)
                quadTo(450f, 574f, 450f, 640f)
                lineTo(450f, 680f)
                lineTo(330f, 680f)
                lineTo(330f, 785f)
                quadTo(364f, 802f, 401.7f, 811f)
                quadTo(439.4f, 820f, 480f, 820f)
                close()
            }
        }.build()
        return _Globe!!
    }

@Suppress("ObjectPropertyName")
private var _Globe: ImageVector? = null
