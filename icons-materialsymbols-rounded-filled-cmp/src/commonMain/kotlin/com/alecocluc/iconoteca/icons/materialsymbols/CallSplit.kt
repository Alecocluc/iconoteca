package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CallSplit: ImageVector
    get() {
        if (_CallSplit != null) {
            return _CallSplit!!
        }
        _CallSplit = ImageVector.Builder(
            name = "CallSplit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 262f)
                lineTo(220f, 355f)
                quadTo(220f, 367.75f, 211.32f, 376.37f)
                quadTo(202.65f, 385f, 189.82f, 385f)
                quadTo(177f, 385f, 168.5f, 376.37f)
                quadTo(160f, 367.75f, 160f, 355f)
                lineTo(160f, 190f)
                quadTo(160f, 177.25f, 168.63f, 168.62f)
                quadTo(177.25f, 160f, 190f, 160f)
                lineTo(355f, 160f)
                quadTo(367.75f, 160f, 376.38f, 168.68f)
                quadTo(385f, 177.35f, 385f, 190.18f)
                quadTo(385f, 203f, 376.38f, 211.5f)
                quadTo(367.75f, 220f, 355f, 220f)
                lineTo(263f, 220f)
                lineTo(494f, 451f)
                quadTo(502f, 459f, 507f, 470.28f)
                quadTo(512f, 481.56f, 512f, 494f)
                lineTo(512f, 770f)
                quadTo(512f, 782.75f, 503.32f, 791.37f)
                quadTo(494.65f, 800f, 481.82f, 800f)
                quadTo(469f, 800f, 460.5f, 791.37f)
                quadTo(452f, 782.75f, 452f, 770f)
                lineTo(452f, 494f)
                lineTo(220f, 262f)
                close()
                moveTo(740f, 262f)
                lineTo(586f, 415f)
                quadTo(577.2f, 424f, 565.1f, 424f)
                quadTo(553f, 424f, 544f, 415f)
                quadTo(535f, 406f, 535f, 393.8f)
                quadTo(535f, 381.61f, 544f, 373f)
                lineTo(697f, 220f)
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
                lineTo(740f, 262f)
                close()
            }
        }.build()
        return _CallSplit!!
    }

@Suppress("ObjectPropertyName")
private var _CallSplit: ImageVector? = null
