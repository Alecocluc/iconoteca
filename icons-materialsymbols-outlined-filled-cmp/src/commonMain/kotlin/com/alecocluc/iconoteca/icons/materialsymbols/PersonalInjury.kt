package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PersonalInjury: ImageVector
    get() {
        if (_PersonalInjury != null) {
            return _PersonalInjury!!
        }
        _PersonalInjury = ImageVector.Builder(
            name = "PersonalInjury",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(373.5f, 336.5f)
                quadTo(330f, 293f, 330f, 230f)
                quadTo(330f, 167f, 373.5f, 123.5f)
                quadTo(417f, 80f, 480f, 80f)
                quadTo(543f, 80f, 586.5f, 123.5f)
                quadTo(630f, 167f, 630f, 230f)
                quadTo(630f, 293f, 586.5f, 336.5f)
                quadTo(543f, 380f, 480f, 380f)
                quadTo(417f, 380f, 373.5f, 336.5f)
                close()
                moveTo(390f, 820f)
                quadTo(373f, 820f, 361.5f, 808.5f)
                quadTo(350f, 797f, 350f, 780f)
                quadTo(350f, 763f, 361.5f, 751.5f)
                quadTo(373f, 740f, 390f, 740f)
                lineTo(481f, 740f)
                lineTo(444f, 820f)
                lineTo(390f, 820f)
                close()
                moveTo(160f, 880f)
                lineTo(160f, 616f)
                quadTo(160f, 581f, 178f, 552.5f)
                quadTo(196f, 524f, 228f, 510f)
                quadTo(288f, 483f, 351f, 466.5f)
                quadTo(414f, 450f, 480f, 450f)
                quadTo(512f, 450f, 543f, 454f)
                quadTo(574f, 458f, 604f, 466f)
                lineTo(508f, 680f)
                lineTo(390f, 680f)
                quadTo(348f, 680f, 319f, 709f)
                quadTo(290f, 738f, 290f, 780f)
                quadTo(290f, 822f, 319f, 851f)
                quadTo(348f, 880f, 390f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(663f, 880f)
                lineTo(663f, 483f)
                quadTo(680f, 489f, 697f, 495.5f)
                quadTo(714f, 502f, 731f, 510f)
                quadTo(763f, 524f, 781.5f, 552.5f)
                quadTo(800f, 581f, 800f, 616f)
                lineTo(800f, 820f)
                quadTo(800f, 845f, 782.5f, 862.5f)
                quadTo(765f, 880f, 740f, 880f)
                lineTo(663f, 880f)
                close()
            }
        }.build()
        return _PersonalInjury!!
    }

@Suppress("ObjectPropertyName")
private var _PersonalInjury: ImageVector? = null
