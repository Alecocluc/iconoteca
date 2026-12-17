package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Upgrade: ImageVector
    get() {
        if (_Upgrade != null) {
            return _Upgrade!!
        }
        _Upgrade = ImageVector.Builder(
            name = "Upgrade",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 800f)
                quadTo(297f, 800f, 288.5f, 791.5f)
                quadTo(280f, 783f, 280f, 770f)
                quadTo(280f, 757f, 288.5f, 748.5f)
                quadTo(297f, 740f, 310f, 740f)
                lineTo(650f, 740f)
                quadTo(663f, 740f, 671.5f, 748.5f)
                quadTo(680f, 757f, 680f, 770f)
                quadTo(680f, 783f, 671.5f, 791.5f)
                quadTo(663f, 800f, 650f, 800f)
                lineTo(310f, 800f)
                close()
                moveTo(458.5f, 621.5f)
                quadTo(450f, 613f, 450f, 600f)
                lineTo(450f, 274f)
                lineTo(350f, 374f)
                quadTo(341f, 383f, 329f, 383f)
                quadTo(317f, 383f, 308f, 374f)
                quadTo(299f, 365f, 299f, 353f)
                quadTo(299f, 341f, 308f, 332f)
                lineTo(459f, 181f)
                quadTo(464f, 176f, 469f, 174f)
                quadTo(474f, 172f, 480f, 172f)
                quadTo(486f, 172f, 491f, 174f)
                quadTo(496f, 176f, 501f, 181f)
                lineTo(652f, 332f)
                quadTo(661f, 341f, 661f, 353f)
                quadTo(661f, 365f, 652f, 374f)
                quadTo(643f, 383f, 631f, 383f)
                quadTo(619f, 383f, 610f, 374f)
                lineTo(510f, 274f)
                lineTo(510f, 600f)
                quadTo(510f, 613f, 501.5f, 621.5f)
                quadTo(493f, 630f, 480f, 630f)
                quadTo(467f, 630f, 458.5f, 621.5f)
                close()
            }
        }.build()
        return _Upgrade!!
    }

@Suppress("ObjectPropertyName")
private var _Upgrade: ImageVector? = null
