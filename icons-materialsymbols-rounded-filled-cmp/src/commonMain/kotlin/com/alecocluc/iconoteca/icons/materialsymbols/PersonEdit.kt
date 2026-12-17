package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PersonEdit: ImageVector
    get() {
        if (_PersonEdit != null) {
            return _PersonEdit!!
        }
        _PersonEdit = ImageVector.Builder(
            name = "PersonEdit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(560f, 810f)
                lineTo(560f, 742f)
                quadTo(560f, 730f, 565f, 718.5f)
                quadTo(570f, 707f, 578f, 699f)
                lineTo(781f, 497f)
                quadTo(790f, 488f, 801f, 484f)
                quadTo(812f, 480f, 823f, 480f)
                quadTo(835f, 480f, 846f, 484.5f)
                quadTo(857f, 489f, 866f, 498f)
                lineTo(903f, 535f)
                quadTo(912f, 544f, 916f, 555f)
                quadTo(920f, 566f, 920f, 577f)
                quadTo(920f, 588f, 915.5f, 599.5f)
                quadTo(911f, 611f, 902f, 620f)
                lineTo(701f, 822f)
                quadTo(693f, 830f, 681.5f, 835f)
                quadTo(670f, 840f, 658f, 840f)
                lineTo(590f, 840f)
                quadTo(577f, 840f, 568.5f, 831.5f)
                quadTo(560f, 823f, 560f, 810f)
                close()
                moveTo(160f, 770f)
                lineTo(160f, 706f)
                quadTo(160f, 668f, 179f, 641f)
                quadTo(198f, 614f, 228f, 600f)
                quadTo(295f, 570f, 356.5f, 555f)
                quadTo(418f, 540f, 480f, 540f)
                quadTo(518f, 540f, 555f, 546f)
                quadTo(592f, 552f, 630f, 563f)
                lineTo(527f, 666f)
                quadTo(514f, 679f, 507f, 695f)
                quadTo(500f, 711f, 500f, 729f)
                lineTo(500f, 800f)
                lineTo(190f, 800f)
                quadTo(177f, 800f, 168.5f, 791.5f)
                quadTo(160f, 783f, 160f, 770f)
                close()
                moveTo(823f, 616f)
                lineTo(860f, 577f)
                lineTo(823f, 540f)
                lineTo(785f, 578f)
                lineTo(823f, 616f)
                close()
                moveTo(373.5f, 435.5f)
                quadTo(330f, 392f, 330f, 329f)
                quadTo(330f, 266f, 373.5f, 222.5f)
                quadTo(417f, 179f, 480f, 179f)
                quadTo(543f, 179f, 586.5f, 222.5f)
                quadTo(630f, 266f, 630f, 329f)
                quadTo(630f, 392f, 586.5f, 435.5f)
                quadTo(543f, 479f, 480f, 479f)
                quadTo(417f, 479f, 373.5f, 435.5f)
                close()
            }
        }.build()
        return _PersonEdit!!
    }

@Suppress("ObjectPropertyName")
private var _PersonEdit: ImageVector? = null
