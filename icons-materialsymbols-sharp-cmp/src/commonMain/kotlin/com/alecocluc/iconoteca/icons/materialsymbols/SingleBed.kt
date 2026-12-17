package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SingleBed: ImageVector
    get() {
        if (_SingleBed != null) {
            return _SingleBed!!
        }
        _SingleBed = ImageVector.Builder(
            name = "SingleBed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 760f)
                lineTo(225.7f, 760f)
                lineTo(206f, 680f)
                lineTo(160f, 680f)
                lineTo(160f, 404f)
                lineTo(246f, 404f)
                lineTo(246f, 200f)
                lineTo(713f, 200f)
                lineTo(713f, 404f)
                lineTo(800f, 404f)
                lineTo(800f, 680f)
                lineTo(754f, 680f)
                lineTo(734.22f, 760f)
                lineTo(703.78f, 760f)
                lineTo(684f, 680f)
                lineTo(277f, 680f)
                lineTo(256f, 760f)
                close()
                moveTo(510f, 404f)
                lineTo(653f, 404f)
                lineTo(653f, 260f)
                lineTo(510f, 260f)
                lineTo(510f, 404f)
                close()
                moveTo(306f, 404f)
                lineTo(450f, 404f)
                lineTo(450f, 260f)
                lineTo(306f, 260f)
                lineTo(306f, 404f)
                close()
                moveTo(220f, 620f)
                lineTo(740f, 620f)
                lineTo(740f, 464f)
                lineTo(220f, 464f)
                lineTo(220f, 620f)
                close()
                moveTo(740f, 620f)
                lineTo(220f, 620f)
                lineTo(740f, 620f)
                close()
            }
        }.build()
        return _SingleBed!!
    }

@Suppress("ObjectPropertyName")
private var _SingleBed: ImageVector? = null
