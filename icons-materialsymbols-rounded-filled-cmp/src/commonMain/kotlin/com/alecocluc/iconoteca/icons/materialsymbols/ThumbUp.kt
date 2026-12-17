package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ThumbUp: ImageVector
    get() {
        if (_ThumbUp != null) {
            return _ThumbUp!!
        }
        _ThumbUp = ImageVector.Builder(
            name = "ThumbUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(860f, 328f)
                quadTo(883f, 328f, 901.5f, 346.5f)
                quadTo(920f, 365f, 920f, 388f)
                lineTo(920f, 470f)
                quadTo(920f, 481f, 917.5f, 495.5f)
                quadTo(915f, 510f, 910f, 521f)
                lineTo(794f, 789f)
                quadTo(785f, 810f, 764.5f, 825f)
                quadTo(744f, 840f, 721f, 840f)
                lineTo(314f, 840f)
                quadTo(289f, 840f, 271.5f, 822.5f)
                quadTo(254f, 805f, 254f, 780f)
                lineTo(254f, 352f)
                quadTo(254f, 341f, 258.5f, 330f)
                quadTo(263f, 319f, 271f, 311f)
                lineTo(478f, 93f)
                quadTo(492f, 79f, 511.5f, 76f)
                quadTo(531f, 73f, 548f, 83f)
                quadTo(565f, 93f, 573.5f, 111f)
                quadTo(582f, 129f, 578f, 148f)
                lineTo(540f, 328f)
                lineTo(860f, 328f)
                close()
                moveTo(137f, 840f)
                quadTo(114f, 840f, 97f, 823f)
                quadTo(80f, 806f, 80f, 783f)
                lineTo(80f, 385f)
                quadTo(80f, 362f, 97f, 345f)
                quadTo(114f, 328f, 137f, 328f)
                quadTo(160f, 328f, 177f, 345f)
                quadTo(194f, 362f, 194f, 385f)
                lineTo(194f, 783f)
                quadTo(194f, 806f, 177f, 823f)
                quadTo(160f, 840f, 137f, 840f)
                close()
            }
        }.build()
        return _ThumbUp!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbUp: ImageVector? = null
