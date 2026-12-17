package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TurnSlightRight: ImageVector
    get() {
        if (_TurnSlightRight != null) {
            return _TurnSlightRight!!
        }
        _TurnSlightRight = ImageVector.Builder(
            name = "TurnSlightRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(368.5f, 791.37f)
                quadTo(360f, 782.75f, 360f, 770f)
                lineTo(360f, 502f)
                quadTo(360f, 489.91f, 365f, 478.96f)
                quadTo(370f, 468f, 378f, 460f)
                lineTo(618f, 220f)
                lineTo(521f, 220f)
                quadTo(508.25f, 220f, 499.63f, 211.32f)
                quadTo(491f, 202.65f, 491f, 189.82f)
                quadTo(491f, 177f, 499.63f, 168.5f)
                quadTo(508.25f, 160f, 521f, 160f)
                lineTo(690f, 160f)
                quadTo(702.75f, 160f, 711.38f, 168.62f)
                quadTo(720f, 177.25f, 720f, 190f)
                lineTo(720f, 359f)
                quadTo(720f, 371.75f, 711.32f, 380.37f)
                quadTo(702.65f, 389f, 689.82f, 389f)
                quadTo(677f, 389f, 668.5f, 380.37f)
                quadTo(660f, 371.75f, 660f, 359f)
                lineTo(660f, 262f)
                lineTo(420f, 502f)
                lineTo(420f, 770f)
                quadTo(420f, 782.75f, 411.32f, 791.37f)
                quadTo(402.65f, 800f, 389.82f, 800f)
                quadTo(377f, 800f, 368.5f, 791.37f)
                close()
            }
        }.build()
        return _TurnSlightRight!!
    }

@Suppress("ObjectPropertyName")
private var _TurnSlightRight: ImageVector? = null
