package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.GMobiledata: ImageVector
    get() {
        if (_GMobiledata != null) {
            return _GMobiledata!!
        }
        _GMobiledata = ImageVector.Builder(
            name = "GMobiledata",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340f, 680f)
                quadTo(316f, 680f, 298f, 662f)
                quadTo(280f, 644f, 280f, 620f)
                lineTo(280f, 340f)
                quadTo(280f, 316f, 298f, 298f)
                quadTo(316f, 280f, 340f, 280f)
                lineTo(606f, 280f)
                quadTo(618.75f, 280f, 627.38f, 288.68f)
                quadTo(636f, 297.35f, 636f, 310.18f)
                quadTo(636f, 323f, 627.38f, 331.5f)
                quadTo(618.75f, 340f, 606f, 340f)
                lineTo(340f, 340f)
                lineTo(340f, 620f)
                lineTo(580f, 620f)
                lineTo(580f, 510f)
                lineTo(469f, 510f)
                quadTo(456.25f, 510f, 447.63f, 501.32f)
                quadTo(439f, 492.65f, 439f, 479.82f)
                quadTo(439f, 467f, 447.63f, 458.5f)
                quadTo(456.25f, 450f, 469f, 450f)
                lineTo(610f, 450f)
                quadTo(622.75f, 450f, 631.38f, 458.62f)
                quadTo(640f, 467.25f, 640f, 480f)
                lineTo(640f, 620f)
                quadTo(640f, 644f, 622f, 662f)
                quadTo(604f, 680f, 580f, 680f)
                lineTo(340f, 680f)
                close()
            }
        }.build()
        return _GMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var _GMobiledata: ImageVector? = null
