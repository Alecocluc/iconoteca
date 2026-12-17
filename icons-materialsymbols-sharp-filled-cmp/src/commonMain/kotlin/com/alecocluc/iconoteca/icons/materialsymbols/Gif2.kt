package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Gif2: ImageVector
    get() {
        if (_Gif2 != null) {
            return _Gif2!!
        }
        _Gif2 = ImageVector.Builder(
            name = "Gif2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 680f)
                lineTo(80f, 280f)
                lineTo(389f, 280f)
                lineTo(389f, 340f)
                lineTo(140f, 340f)
                lineTo(140f, 620f)
                lineTo(330f, 620f)
                lineTo(330f, 510f)
                lineTo(250f, 510f)
                lineTo(250f, 450f)
                lineTo(390f, 450f)
                lineTo(390f, 680f)
                lineTo(80f, 680f)
                close()
                moveTo(485f, 680f)
                lineTo(485f, 280f)
                lineTo(545f, 280f)
                lineTo(545f, 680f)
                lineTo(485f, 680f)
                close()
                moveTo(640f, 680f)
                lineTo(640f, 280f)
                lineTo(920f, 280f)
                lineTo(920f, 340f)
                lineTo(700f, 340f)
                lineTo(700f, 460f)
                lineTo(880f, 460f)
                lineTo(880f, 520f)
                lineTo(700f, 520f)
                lineTo(700f, 680f)
                lineTo(640f, 680f)
                close()
            }
        }.build()
        return _Gif2!!
    }

@Suppress("ObjectPropertyName")
private var _Gif2: ImageVector? = null
