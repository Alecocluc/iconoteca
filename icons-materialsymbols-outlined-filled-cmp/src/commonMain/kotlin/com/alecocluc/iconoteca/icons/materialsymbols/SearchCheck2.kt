package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SearchCheck2: ImageVector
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
                quadTo(720f, 459f, 700.5f, 510f)
                quadTo(681f, 561f, 646f, 603f)
                lineTo(880f, 837f)
                lineTo(838f, 880f)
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
