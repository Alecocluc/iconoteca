package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SearchCheck2: ImageVector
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
                moveTo(584.5f, 583.24f)
                quadTo(660f, 507.47f, 660f, 399.24f)
                quadTo(660f, 291f, 584.24f, 215.5f)
                quadTo(508.47f, 140f, 400.24f, 140f)
                quadTo(292f, 140f, 216.5f, 215.76f)
                quadTo(141f, 291.53f, 141f, 399.76f)
                quadTo(141f, 508f, 216.76f, 583.5f)
                quadTo(292.53f, 659f, 400.76f, 659f)
                quadTo(509f, 659f, 584.5f, 583.24f)
                close()
                moveTo(356f, 530f)
                lineTo(564f, 322f)
                lineTo(522f, 279f)
                lineTo(356f, 445f)
                lineTo(269f, 357f)
                lineTo(226f, 399f)
                lineTo(356f, 530f)
                close()
                moveTo(401f, 719f)
                quadTo(268f, 719f, 174.5f, 625.5f)
                quadTo(81f, 532f, 81f, 399f)
                quadTo(81f, 266f, 174.5f, 173f)
                quadTo(268f, 80f, 401f, 80f)
                quadTo(534f, 80f, 627f, 173.5f)
                quadTo(720f, 267f, 720f, 400f)
                quadTo(720f, 459f, 700.67f, 509.91f)
                quadTo(681.34f, 560.83f, 646f, 603f)
                lineTo(880f, 837f)
                lineTo(838f, 880f)
                lineTo(604f, 646f)
                quadTo(561.54f, 680.87f, 510.27f, 699.93f)
                quadTo(459f, 719f, 401f, 719f)
                close()
                moveTo(401f, 399f)
                close()
            }
        }.build()
        return _SearchCheck2!!
    }

@Suppress("ObjectPropertyName")
private var _SearchCheck2: ImageVector? = null
