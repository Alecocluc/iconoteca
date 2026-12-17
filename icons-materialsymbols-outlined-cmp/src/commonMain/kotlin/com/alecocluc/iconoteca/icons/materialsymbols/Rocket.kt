package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Rocket: ImageVector
    get() {
        if (_Rocket != null) {
            return _Rocket!!
        }
        _Rocket = ImageVector.Builder(
            name = "Rocket",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 792f)
                lineTo(326f, 749f)
                quadTo(313f, 711f, 303.5f, 672f)
                quadTo(294f, 633f, 287f, 593f)
                lineTo(220f, 638f)
                lineTo(220f, 792f)
                close()
                moveTo(386f, 740f)
                lineTo(574f, 740f)
                quadTo(596f, 681f, 608f, 622.5f)
                quadTo(620f, 564f, 620f, 520f)
                quadTo(620f, 405f, 587f, 318f)
                quadTo(554f, 231f, 480f, 153f)
                quadTo(406f, 231f, 373f, 318f)
                quadTo(340f, 405f, 340f, 520f)
                quadTo(340f, 564f, 352f, 622.5f)
                quadTo(364f, 681f, 386f, 740f)
                close()
                moveTo(430.5f, 489.5f)
                quadTo(410f, 469f, 410f, 440f)
                quadTo(410f, 411f, 430.5f, 390.5f)
                quadTo(451f, 370f, 480f, 370f)
                quadTo(509f, 370f, 529.5f, 390.5f)
                quadTo(550f, 411f, 550f, 440f)
                quadTo(550f, 469f, 529.5f, 489.5f)
                quadTo(509f, 510f, 480f, 510f)
                quadTo(451f, 510f, 430.5f, 489.5f)
                close()
                moveTo(740f, 792f)
                lineTo(740f, 638f)
                lineTo(673f, 593f)
                quadTo(666f, 633f, 656.5f, 672f)
                quadTo(647f, 711f, 634f, 749f)
                lineTo(740f, 792f)
                close()
                moveTo(480f, 71f)
                quadTo(582f, 161f, 631f, 270.5f)
                quadTo(680f, 380f, 680f, 520f)
                lineTo(680f, 525f)
                lineTo(773f, 588f)
                quadTo(786f, 596f, 793f, 609f)
                quadTo(800f, 622f, 800f, 637f)
                lineTo(800f, 880f)
                lineTo(600f, 800f)
                lineTo(360f, 800f)
                lineTo(160f, 880f)
                lineTo(160f, 637f)
                quadTo(160f, 622f, 167f, 609f)
                quadTo(174f, 596f, 187f, 588f)
                lineTo(280f, 525f)
                lineTo(280f, 520f)
                quadTo(280f, 380f, 329f, 270.5f)
                quadTo(378f, 161f, 480f, 71f)
                close()
            }
        }.build()
        return _Rocket!!
    }

@Suppress("ObjectPropertyName")
private var _Rocket: ImageVector? = null
