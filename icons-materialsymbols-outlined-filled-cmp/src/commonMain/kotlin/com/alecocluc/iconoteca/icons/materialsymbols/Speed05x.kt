package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Speed05x: ImageVector
    get() {
        if (_Speed05x != null) {
            return _Speed05x!!
        }
        _Speed05x = ImageVector.Builder(
            name = "Speed05x",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 683f)
                lineTo(120f, 623f)
                lineTo(180f, 623f)
                lineTo(180f, 683f)
                lineTo(120f, 683f)
                close()
                moveTo(539f, 680f)
                lineTo(653f, 474f)
                lineTo(544f, 280f)
                lineTo(609f, 280f)
                lineTo(689f, 423f)
                lineTo(768f, 280f)
                lineTo(833f, 280f)
                lineTo(725f, 474f)
                lineTo(840f, 680f)
                lineTo(776f, 680f)
                lineTo(689f, 526f)
                lineTo(604f, 680f)
                lineTo(539f, 680f)
                close()
                moveTo(240f, 683f)
                lineTo(240f, 623f)
                lineTo(410f, 623f)
                lineTo(410f, 508f)
                lineTo(240f, 508f)
                lineTo(240f, 277f)
                lineTo(470f, 277f)
                lineTo(470f, 337f)
                lineTo(300f, 337f)
                lineTo(300f, 448f)
                lineTo(410f, 448f)
                quadTo(434f, 448f, 452f, 466f)
                quadTo(470f, 484f, 470f, 508f)
                lineTo(470f, 623f)
                quadTo(470f, 647f, 452f, 665f)
                quadTo(434f, 683f, 410f, 683f)
                lineTo(240f, 683f)
                close()
            }
        }.build()
        return _Speed05x!!
    }

@Suppress("ObjectPropertyName")
private var _Speed05x: ImageVector? = null
