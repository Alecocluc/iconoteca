package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.EventSeat: ImageVector
    get() {
        if (_EventSeat != null) {
            return _EventSeat!!
        }
        _EventSeat = ImageVector.Builder(
            name = "EventSeat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 840f)
                lineTo(160f, 620f)
                lineTo(800f, 620f)
                lineTo(800f, 840f)
                lineTo(740f, 840f)
                lineTo(740f, 680f)
                lineTo(220f, 680f)
                lineTo(220f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(120f, 550f)
                lineTo(120f, 450f)
                lineTo(220f, 450f)
                lineTo(220f, 550f)
                lineTo(120f, 550f)
                close()
                moveTo(280f, 560f)
                lineTo(280f, 120f)
                lineTo(680f, 120f)
                lineTo(680f, 560f)
                lineTo(280f, 560f)
                close()
                moveTo(740f, 550f)
                lineTo(740f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 550f)
                lineTo(740f, 550f)
                close()
                moveTo(340f, 500f)
                lineTo(620f, 500f)
                lineTo(620f, 180f)
                lineTo(340f, 180f)
                lineTo(340f, 500f)
                close()
                moveTo(340f, 500f)
                lineTo(620f, 500f)
                lineTo(340f, 500f)
                close()
            }
        }.build()
        return _EventSeat!!
    }

@Suppress("ObjectPropertyName")
private var _EventSeat: ImageVector? = null
