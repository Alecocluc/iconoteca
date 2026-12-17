package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SearchCheck2: ImageVector
    get() {
        if (_SearchCheck2 != null) {
            return _SearchCheck2!!
        }
        _SearchCheck2 = ImageVector.Builder(
            name = "SearchCheck2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(356f, 445f)
                lineTo(290f, 378f)
                quadTo(281f, 369f, 269f, 369f)
                quadTo(257f, 369f, 248f, 378f)
                quadTo(239f, 387f, 238.5f, 399.5f)
                quadTo(238f, 412f, 247f, 421f)
                lineTo(335f, 509f)
                quadTo(344f, 518f, 356f, 518f)
                quadTo(368f, 518f, 377f, 509f)
                lineTo(543f, 343f)
                quadTo(552f, 334f, 552f, 322f)
                quadTo(552f, 310f, 543f, 301f)
                quadTo(534f, 292f, 521.5f, 292f)
                quadTo(509f, 292f, 500f, 301f)
                lineTo(356f, 445f)
                close()
                moveTo(401f, 719f)
                quadTo(268f, 719f, 174.5f, 625.5f)
                quadTo(81f, 532f, 81f, 399f)
                quadTo(81f, 266f, 174.5f, 173f)
                quadTo(268f, 80f, 401f, 80f)
                quadTo(534f, 80f, 627f, 173f)
                quadTo(720f, 266f, 720f, 399f)
                quadTo(720f, 458f, 700.5f, 509.5f)
                quadTo(681f, 561f, 646f, 603f)
                lineTo(859f, 816f)
                quadTo(868f, 825f, 868f, 837f)
                quadTo(868f, 849f, 859f, 858f)
                quadTo(850f, 867f, 837.5f, 867f)
                quadTo(825f, 867f, 816f, 858f)
                lineTo(604f, 646f)
                quadTo(562f, 681f, 510.5f, 700f)
                quadTo(459f, 719f, 401f, 719f)
                close()
            }
        }.build()
        return _SearchCheck2!!
    }

@Suppress("ObjectPropertyName")
private var _SearchCheck2: ImageVector? = null
