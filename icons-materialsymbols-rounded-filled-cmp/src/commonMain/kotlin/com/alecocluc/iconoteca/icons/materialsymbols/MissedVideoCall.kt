package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MissedVideoCall: ImageVector
    get() {
        if (_MissedVideoCall != null) {
            return _MissedVideoCall!!
        }
        _MissedVideoCall = ImageVector.Builder(
            name = "MissedVideoCall",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 615f)
                quadTo(445f, 613f, 450f, 608f)
                lineTo(583f, 475f)
                quadTo(592f, 466f, 592f, 453.5f)
                quadTo(592f, 441f, 583f, 432f)
                quadTo(574f, 423f, 561.5f, 423f)
                quadTo(549f, 423f, 540f, 432f)
                lineTo(429f, 543f)
                lineTo(306f, 420f)
                lineTo(366f, 420f)
                quadTo(379f, 420f, 387.5f, 411.5f)
                quadTo(396f, 403f, 396f, 390f)
                quadTo(396f, 377f, 387.5f, 368.5f)
                quadTo(379f, 360f, 366f, 360f)
                lineTo(230f, 360f)
                quadTo(217f, 360f, 208.5f, 368.5f)
                quadTo(200f, 377f, 200f, 390f)
                lineTo(200f, 520f)
                quadTo(200f, 533f, 208.5f, 541.5f)
                quadTo(217f, 550f, 230f, 550f)
                quadTo(243f, 550f, 251.5f, 541.5f)
                quadTo(260f, 533f, 260f, 520f)
                lineTo(260f, 460f)
                lineTo(408f, 608f)
                quadTo(413f, 613f, 418f, 615f)
                quadTo(423f, 617f, 429f, 617f)
                quadTo(435f, 617f, 440f, 615f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(660f, 160f)
                quadTo(684f, 160f, 702f, 178f)
                quadTo(720f, 196f, 720f, 220f)
                lineTo(720f, 435f)
                lineTo(854f, 301f)
                quadTo(861f, 294f, 870.5f, 297.5f)
                quadTo(880f, 301f, 880f, 311f)
                lineTo(880f, 649f)
                quadTo(880f, 659f, 870.5f, 662.5f)
                quadTo(861f, 666f, 854f, 659f)
                lineTo(720f, 525f)
                lineTo(720f, 740f)
                quadTo(720f, 764f, 702f, 782f)
                quadTo(684f, 800f, 660f, 800f)
                lineTo(140f, 800f)
                close()
            }
        }.build()
        return _MissedVideoCall!!
    }

@Suppress("ObjectPropertyName")
private var _MissedVideoCall: ImageVector? = null
