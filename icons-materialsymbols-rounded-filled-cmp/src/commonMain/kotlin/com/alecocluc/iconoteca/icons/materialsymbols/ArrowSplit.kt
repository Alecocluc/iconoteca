package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowSplit: ImageVector
    get() {
        if (_ArrowSplit != null) {
            return _ArrowSplit!!
        }
        _ArrowSplit = ImageVector.Builder(
            name = "ArrowSplit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 512f)
                quadTo(177.25f, 512f, 168.63f, 503.32f)
                quadTo(160f, 494.65f, 160f, 481.82f)
                quadTo(160f, 469f, 168.63f, 460.5f)
                quadTo(177.25f, 452f, 190f, 452f)
                lineTo(466f, 452f)
                lineTo(698f, 220f)
                lineTo(605f, 220f)
                quadTo(592.25f, 220f, 583.63f, 211.32f)
                quadTo(575f, 202.65f, 575f, 189.82f)
                quadTo(575f, 177f, 583.63f, 168.5f)
                quadTo(592.25f, 160f, 605f, 160f)
                lineTo(770f, 160f)
                quadTo(782.75f, 160f, 791.38f, 168.62f)
                quadTo(800f, 177.25f, 800f, 190f)
                lineTo(800f, 355f)
                quadTo(800f, 367.75f, 791.32f, 376.37f)
                quadTo(782.65f, 385f, 769.82f, 385f)
                quadTo(757f, 385f, 748.5f, 376.37f)
                quadTo(740f, 367.75f, 740f, 355f)
                lineTo(740f, 263f)
                lineTo(509f, 494f)
                quadTo(501f, 502f, 489.72f, 507f)
                quadTo(478.44f, 512f, 466f, 512f)
                lineTo(190f, 512f)
                close()
                moveTo(605f, 800f)
                quadTo(592.25f, 800f, 583.63f, 791.32f)
                quadTo(575f, 782.65f, 575f, 769.82f)
                quadTo(575f, 757f, 583.63f, 748.5f)
                quadTo(592.25f, 740f, 605f, 740f)
                lineTo(698f, 740f)
                lineTo(545f, 586f)
                quadTo(536f, 577.2f, 536f, 565.1f)
                quadTo(536f, 553f, 545f, 544f)
                quadTo(554f, 535f, 566.2f, 535f)
                quadTo(578.39f, 535f, 587f, 544f)
                lineTo(740f, 697f)
                lineTo(740f, 605f)
                quadTo(740f, 592.25f, 748.68f, 583.62f)
                quadTo(757.35f, 575f, 770.18f, 575f)
                quadTo(783f, 575f, 791.5f, 583.62f)
                quadTo(800f, 592.25f, 800f, 605f)
                lineTo(800f, 770f)
                quadTo(800f, 782.75f, 791.38f, 791.37f)
                quadTo(782.75f, 800f, 770f, 800f)
                lineTo(605f, 800f)
                close()
            }
        }.build()
        return _ArrowSplit!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSplit: ImageVector? = null
