package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Token: ImageVector
    get() {
        if (_Token != null) {
            return _Token!!
        }
        _Token = ImageVector.Builder(
            name = "Token",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(366f, 382f)
                quadTo(389f, 359f, 418.5f, 344.5f)
                quadTo(448f, 330f, 480f, 330f)
                quadTo(512f, 330f, 541.5f, 344.5f)
                quadTo(571f, 359f, 594f, 382f)
                lineTo(807f, 257f)
                lineTo(509f, 95f)
                quadTo(495f, 87f, 480f, 87f)
                quadTo(465f, 87f, 451f, 95f)
                lineTo(153f, 257f)
                lineTo(366f, 382f)
                close()
                moveTo(450f, 863f)
                lineTo(450f, 627f)
                quadTo(398f, 613f, 364f, 572.5f)
                quadTo(330f, 532f, 330f, 480f)
                quadTo(330f, 470f, 331f, 459f)
                quadTo(332f, 448f, 337f, 435f)
                lineTo(120f, 306f)
                lineTo(120f, 639f)
                quadTo(120f, 656f, 128f, 669.5f)
                quadTo(136f, 683f, 150f, 691f)
                lineTo(450f, 863f)
                close()
                moveTo(480f, 570f)
                quadTo(518f, 570f, 544f, 543.5f)
                quadTo(570f, 517f, 570f, 480f)
                quadTo(570f, 442f, 544f, 416f)
                quadTo(518f, 390f, 480f, 390f)
                quadTo(443f, 390f, 416.5f, 416f)
                quadTo(390f, 442f, 390f, 480f)
                quadTo(390f, 517f, 416.5f, 543.5f)
                quadTo(443f, 570f, 480f, 570f)
                close()
                moveTo(510f, 863f)
                lineTo(810f, 691f)
                quadTo(824f, 683f, 832f, 669.5f)
                quadTo(840f, 656f, 840f, 639f)
                lineTo(840f, 306f)
                lineTo(623f, 435f)
                quadTo(628f, 449f, 629f, 459.5f)
                quadTo(630f, 470f, 630f, 480f)
                quadTo(630f, 532f, 596f, 572.5f)
                quadTo(562f, 613f, 510f, 627f)
                lineTo(510f, 863f)
                close()
            }
        }.build()
        return _Token!!
    }

@Suppress("ObjectPropertyName")
private var _Token: ImageVector? = null
