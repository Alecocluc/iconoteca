package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PersonApron: ImageVector
    get() {
        if (_PersonApron != null) {
            return _PersonApron!!
        }
        _PersonApron = ImageVector.Builder(
            name = "PersonApron",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(640f, 800f)
                lineTo(640f, 566f)
                quadTo(663f, 573f, 685.5f, 581.5f)
                quadTo(708f, 590f, 731f, 600f)
                quadTo(763f, 614f, 781.5f, 642.5f)
                quadTo(800f, 671f, 800f, 706f)
                lineTo(800f, 740f)
                quadTo(800f, 765f, 782.5f, 782.5f)
                quadTo(765f, 800f, 740f, 800f)
                lineTo(640f, 800f)
                close()
                moveTo(380f, 670f)
                lineTo(380f, 550f)
                quadTo(405f, 545f, 429.5f, 542.5f)
                quadTo(454f, 540f, 480f, 540f)
                quadTo(506f, 540f, 530.5f, 542.5f)
                quadTo(555f, 545f, 580f, 550f)
                lineTo(580f, 670f)
                lineTo(380f, 670f)
                close()
                moveTo(160f, 740f)
                lineTo(160f, 706f)
                quadTo(160f, 671f, 178f, 642.5f)
                quadTo(196f, 614f, 228f, 600f)
                quadTo(251f, 590f, 274f, 581.5f)
                quadTo(297f, 573f, 320f, 565f)
                lineTo(320f, 800f)
                lineTo(220f, 800f)
                quadTo(195f, 800f, 177.5f, 782.5f)
                quadTo(160f, 765f, 160f, 740f)
                close()
            }
        }.build()
        return _PersonApron!!
    }

@Suppress("ObjectPropertyName")
private var _PersonApron: ImageVector? = null
