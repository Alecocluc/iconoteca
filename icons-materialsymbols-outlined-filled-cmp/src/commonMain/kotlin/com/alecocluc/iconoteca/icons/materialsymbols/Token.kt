package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Token: ImageVector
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
                lineTo(153f, 257f)
                lineTo(480f, 80f)
                lineTo(807f, 257f)
                lineTo(594f, 382f)
                quadTo(571f, 359f, 541.5f, 344.5f)
                quadTo(512f, 330f, 480f, 330f)
                quadTo(448f, 330f, 418.5f, 344.5f)
                quadTo(389f, 359f, 366f, 382f)
                close()
                moveTo(450f, 863f)
                lineTo(120f, 674f)
                lineTo(120f, 306f)
                lineTo(337f, 435f)
                quadTo(333f, 446f, 331.5f, 457.5f)
                quadTo(330f, 469f, 330f, 480f)
                quadTo(330f, 533f, 364f, 573f)
                quadTo(398f, 613f, 450f, 627f)
                lineTo(450f, 863f)
                close()
                moveTo(416f, 544f)
                quadTo(390f, 518f, 390f, 480f)
                quadTo(390f, 442f, 416f, 416f)
                quadTo(442f, 390f, 480f, 390f)
                quadTo(518f, 390f, 544f, 416f)
                quadTo(570f, 442f, 570f, 480f)
                quadTo(570f, 518f, 544f, 544f)
                quadTo(518f, 570f, 480f, 570f)
                quadTo(442f, 570f, 416f, 544f)
                close()
                moveTo(510f, 863f)
                lineTo(510f, 627f)
                quadTo(562f, 613f, 596f, 573f)
                quadTo(630f, 533f, 630f, 480f)
                quadTo(630f, 469f, 628.5f, 457.5f)
                quadTo(627f, 446f, 623f, 435f)
                lineTo(840f, 306f)
                lineTo(840f, 674f)
                lineTo(510f, 863f)
                close()
            }
        }.build()
        return _Token!!
    }

@Suppress("ObjectPropertyName")
private var _Token: ImageVector? = null
