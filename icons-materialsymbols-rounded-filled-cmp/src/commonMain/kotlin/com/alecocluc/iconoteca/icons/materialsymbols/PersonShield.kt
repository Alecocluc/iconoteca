package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PersonShield: ImageVector
    get() {
        if (_PersonShield != null) {
            return _PersonShield!!
        }
        _PersonShield = ImageVector.Builder(
            name = "PersonShield",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(716f, 876.5f)
                quadTo(711f, 876f, 706f, 874f)
                quadTo(644f, 851f, 608f, 794f)
                quadTo(572f, 737f, 572f, 668f)
                lineTo(572f, 589f)
                quadTo(572f, 581f, 576.5f, 573.5f)
                quadTo(581f, 566f, 589f, 562f)
                lineTo(713f, 500f)
                quadTo(719f, 497f, 726f, 497f)
                quadTo(733f, 497f, 739f, 500f)
                lineTo(863f, 562f)
                quadTo(871f, 566f, 875.5f, 573.5f)
                quadTo(880f, 581f, 880f, 589f)
                lineTo(880f, 668f)
                quadTo(880f, 737f, 844f, 794f)
                quadTo(808f, 851f, 746f, 874f)
                quadTo(741f, 876f, 736f, 876.5f)
                quadTo(731f, 877f, 726f, 877f)
                quadTo(721f, 877f, 716f, 876.5f)
                close()
                moveTo(220f, 800f)
                quadTo(195f, 800f, 177.5f, 782.5f)
                quadTo(160f, 765f, 160f, 740f)
                lineTo(160f, 706f)
                quadTo(160f, 668f, 179f, 641f)
                quadTo(198f, 614f, 228f, 600f)
                quadTo(288f, 573f, 350.5f, 556.5f)
                quadTo(413f, 540f, 479f, 540f)
                quadTo(493f, 540f, 502.5f, 550f)
                quadTo(512f, 560f, 512f, 574f)
                lineTo(512f, 668f)
                quadTo(512f, 691f, 515.5f, 714f)
                quadTo(519f, 737f, 527f, 760f)
                quadTo(532f, 775f, 523.5f, 787.5f)
                quadTo(515f, 800f, 500f, 800f)
                lineTo(220f, 800f)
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
        return _PersonShield!!
    }

@Suppress("ObjectPropertyName")
private var _PersonShield: ImageVector? = null
