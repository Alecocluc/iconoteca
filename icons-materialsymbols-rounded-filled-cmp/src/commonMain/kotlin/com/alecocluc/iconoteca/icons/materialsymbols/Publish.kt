package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Publish: ImageVector
    get() {
        if (_Publish != null) {
            return _Publish!!
        }
        _Publish = ImageVector.Builder(
            name = "Publish",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 429f)
                lineTo(351f, 528f)
                quadTo(342.2f, 537f, 330.1f, 536.5f)
                quadTo(318f, 536f, 308.61f, 527f)
                quadTo(300f, 518f, 300f, 505.5f)
                quadTo(300f, 493f, 309f, 484f)
                lineTo(459f, 334f)
                quadTo(464f, 329f, 469.13f, 327f)
                quadTo(474.27f, 325f, 480.13f, 325f)
                quadTo(486f, 325f, 491f, 327f)
                quadTo(496f, 329f, 501f, 334f)
                lineTo(652f, 485f)
                quadTo(661f, 494f, 661f, 506f)
                quadTo(661f, 518f, 652.39f, 527f)
                quadTo(643f, 536f, 630.5f, 536f)
                quadTo(618f, 536f, 609f, 527f)
                lineTo(510f, 429f)
                lineTo(510f, 770f)
                quadTo(510f, 782.75f, 501.32f, 791.37f)
                quadTo(492.65f, 800f, 479.82f, 800f)
                quadTo(467f, 800f, 458.5f, 791.37f)
                quadTo(450f, 782.75f, 450f, 770f)
                lineTo(450f, 429f)
                close()
                moveTo(160f, 333f)
                lineTo(160f, 220f)
                quadTo(160f, 196f, 178f, 178f)
                quadTo(196f, 160f, 220f, 160f)
                lineTo(740f, 160f)
                quadTo(764f, 160f, 782f, 178f)
                quadTo(800f, 196f, 800f, 220f)
                lineTo(800f, 333f)
                quadTo(800f, 345.75f, 791.32f, 354.37f)
                quadTo(782.65f, 363f, 769.82f, 363f)
                quadTo(757f, 363f, 748.5f, 354.37f)
                quadTo(740f, 345.75f, 740f, 333f)
                lineTo(740f, 220f)
                lineTo(220f, 220f)
                lineTo(220f, 333f)
                quadTo(220f, 345.75f, 211.32f, 354.37f)
                quadTo(202.65f, 363f, 189.82f, 363f)
                quadTo(177f, 363f, 168.5f, 354.37f)
                quadTo(160f, 345.75f, 160f, 333f)
                close()
            }
        }.build()
        return _Publish!!
    }

@Suppress("ObjectPropertyName")
private var _Publish: ImageVector? = null
