package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Token: ImageVector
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
                moveTo(480f, 880f)
                lineTo(120f, 674f)
                lineTo(120f, 275f)
                lineTo(480f, 80f)
                lineTo(840f, 275f)
                lineTo(840f, 674f)
                lineTo(480f, 880f)
                close()
                moveTo(366f, 382f)
                quadTo(389f, 359f, 418.5f, 344.5f)
                quadTo(448f, 330f, 480f, 330f)
                quadTo(512f, 330f, 541.5f, 344.5f)
                quadTo(571f, 359f, 594f, 382f)
                lineTo(747f, 292f)
                lineTo(480f, 150f)
                lineTo(213f, 292f)
                lineTo(366f, 382f)
                close()
                moveTo(450f, 794f)
                lineTo(450f, 627f)
                quadTo(398f, 613f, 364f, 573f)
                quadTo(330f, 533f, 330f, 480f)
                quadTo(330f, 469f, 331.5f, 457.5f)
                quadTo(333f, 446f, 337f, 435f)
                lineTo(180f, 342f)
                lineTo(180f, 639f)
                lineTo(450f, 794f)
                close()
                moveTo(544f, 544f)
                quadTo(570f, 518f, 570f, 480f)
                quadTo(570f, 442f, 544f, 416f)
                quadTo(518f, 390f, 480f, 390f)
                quadTo(442f, 390f, 416f, 416f)
                quadTo(390f, 442f, 390f, 480f)
                quadTo(390f, 518f, 416f, 544f)
                quadTo(442f, 570f, 480f, 570f)
                quadTo(518f, 570f, 544f, 544f)
                close()
                moveTo(510f, 794f)
                lineTo(780f, 639f)
                lineTo(780f, 342f)
                lineTo(623f, 435f)
                quadTo(627f, 446f, 628.5f, 457.5f)
                quadTo(630f, 469f, 630f, 480f)
                quadTo(630f, 533f, 596f, 573f)
                quadTo(562f, 613f, 510f, 627f)
                lineTo(510f, 794f)
                close()
            }
        }.build()
        return _Token!!
    }

@Suppress("ObjectPropertyName")
private var _Token: ImageVector? = null
