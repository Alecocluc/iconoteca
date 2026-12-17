package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ApprovalDelegation: ImageVector
    get() {
        if (_ApprovalDelegation != null) {
            return _ApprovalDelegation!!
        }
        _ApprovalDelegation = ImageVector.Builder(
            name = "ApprovalDelegation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(570f, 429f)
                lineTo(406f, 265f)
                lineTo(449f, 222f)
                lineTo(570f, 344f)
                lineTo(804f, 111f)
                lineTo(846f, 152f)
                lineTo(570f, 429f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 486f)
                lineTo(234f, 486f)
                lineTo(234f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(606f, 912f)
                lineTo(295f, 823f)
                lineTo(295f, 486f)
                lineTo(389f, 486f)
                lineTo(708f, 606f)
                lineTo(708f, 679f)
                lineTo(568f, 679f)
                lineTo(452f, 641f)
                lineTo(442f, 669f)
                lineTo(558f, 709f)
                lineTo(920f, 709f)
                lineTo(920f, 816f)
                lineTo(606f, 912f)
                close()
            }
        }.build()
        return _ApprovalDelegation!!
    }

@Suppress("ObjectPropertyName")
private var _ApprovalDelegation: ImageVector? = null
