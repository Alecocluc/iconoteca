package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SettingsBrightness: ImageVector
    get() {
        if (_SettingsBrightness != null) {
            return _SettingsBrightness!!
        }
        _SettingsBrightness = ImageVector.Builder(
            name = "SettingsBrightness",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(426f, 622f)
                lineTo(469f, 666f)
                quadTo(473.64f, 671f, 479.82f, 671f)
                quadTo(486f, 671f, 491f, 666f)
                lineTo(535f, 622f)
                lineTo(614f, 622f)
                quadTo(620f, 622f, 624.5f, 617.5f)
                quadTo(629f, 613f, 629f, 607f)
                lineTo(629f, 526f)
                lineTo(667.92f, 487.08f)
                quadTo(673f, 482f, 673f, 475.82f)
                quadTo(673f, 469.64f, 668f, 465f)
                lineTo(629f, 427f)
                lineTo(629f, 347f)
                quadTo(629f, 341f, 624.5f, 336.5f)
                quadTo(620f, 332f, 614f, 332f)
                lineTo(534f, 332f)
                lineTo(491f, 289f)
                quadTo(486.36f, 284f, 480.18f, 284f)
                quadTo(474f, 284f, 469f, 289f)
                lineTo(426f, 332f)
                lineTo(349f, 332f)
                quadTo(343f, 332f, 338.5f, 336.5f)
                quadTo(334f, 341f, 334f, 347f)
                lineTo(334f, 427f)
                lineTo(295.08f, 465.92f)
                quadTo(290f, 471f, 290f, 477.18f)
                quadTo(290f, 483.36f, 295f, 488f)
                lineTo(334f, 527f)
                lineTo(334f, 607f)
                quadTo(334f, 613f, 338.5f, 617.5f)
                quadTo(343f, 622f, 349f, 622f)
                lineTo(426f, 622f)
                close()
                moveTo(480f, 597f)
                lineTo(480f, 359f)
                quadTo(529f, 359f, 563.5f, 393.71f)
                quadTo(598f, 428.42f, 598f, 478f)
                quadTo(598f, 527.58f, 563.58f, 562.29f)
                quadTo(529.17f, 597f, 480f, 597f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _SettingsBrightness!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsBrightness: ImageVector? = null
