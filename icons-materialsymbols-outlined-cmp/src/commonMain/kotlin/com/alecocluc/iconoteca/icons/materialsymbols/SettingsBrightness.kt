package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SettingsBrightness: ImageVector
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
                moveTo(480f, 677f)
                lineTo(535f, 622f)
                lineTo(629f, 622f)
                lineTo(629f, 526f)
                lineTo(679f, 476f)
                lineTo(629f, 427f)
                lineTo(629f, 332f)
                lineTo(534f, 332f)
                lineTo(480f, 278f)
                lineTo(426f, 332f)
                lineTo(334f, 332f)
                lineTo(334f, 427f)
                lineTo(284f, 477f)
                lineTo(334f, 527f)
                lineTo(334f, 622f)
                lineTo(426f, 622f)
                lineTo(480f, 677f)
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
