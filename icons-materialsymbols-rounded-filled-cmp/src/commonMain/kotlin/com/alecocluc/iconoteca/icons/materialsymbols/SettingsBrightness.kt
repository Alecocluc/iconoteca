package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SettingsBrightness: ImageVector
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
                quadTo(474f, 671f, 480f, 671f)
                quadTo(486f, 671f, 491f, 666f)
                lineTo(535f, 622f)
                lineTo(614f, 622f)
                quadTo(620f, 622f, 624.5f, 617.5f)
                quadTo(629f, 613f, 629f, 607f)
                lineTo(629f, 526f)
                lineTo(668f, 487f)
                quadTo(673f, 482f, 673f, 476f)
                quadTo(673f, 470f, 668f, 465f)
                lineTo(629f, 427f)
                lineTo(629f, 347f)
                quadTo(629f, 341f, 624.5f, 336.5f)
                quadTo(620f, 332f, 614f, 332f)
                lineTo(534f, 332f)
                lineTo(491f, 289f)
                quadTo(486f, 284f, 480f, 284f)
                quadTo(474f, 284f, 469f, 289f)
                lineTo(426f, 332f)
                lineTo(349f, 332f)
                quadTo(343f, 332f, 338.5f, 336.5f)
                quadTo(334f, 341f, 334f, 347f)
                lineTo(334f, 427f)
                lineTo(294f, 466f)
                quadTo(289f, 471f, 289f, 477f)
                quadTo(289f, 483f, 294f, 488f)
                lineTo(333f, 527f)
                lineTo(333f, 607f)
                quadTo(333f, 613f, 337.5f, 617.5f)
                quadTo(342f, 622f, 348f, 622f)
                lineTo(426f, 622f)
                close()
                moveTo(480f, 597f)
                lineTo(480f, 359f)
                quadTo(529f, 359f, 563.5f, 393.5f)
                quadTo(598f, 428f, 598f, 478f)
                quadTo(598f, 528f, 563.5f, 562.5f)
                quadTo(529f, 597f, 480f, 597f)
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
            }
        }.build()
        return _SettingsBrightness!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsBrightness: ImageVector? = null
