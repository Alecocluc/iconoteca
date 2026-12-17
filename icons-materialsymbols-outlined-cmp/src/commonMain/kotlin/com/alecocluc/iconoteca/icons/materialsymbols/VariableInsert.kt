package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.VariableInsert: ImageVector
    get() {
        if (_VariableInsert != null) {
            return _VariableInsert!!
        }
        _VariableInsert = ImageVector.Builder(
            name = "VariableInsert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 680f)
                lineTo(120f, 280f)
                lineTo(840f, 280f)
                lineTo(840f, 480f)
                lineTo(780f, 480f)
                lineTo(780f, 340f)
                lineTo(180f, 340f)
                lineTo(180f, 620f)
                lineTo(600f, 620f)
                lineTo(600f, 680f)
                lineTo(120f, 680f)
                close()
                moveTo(180f, 620f)
                lineTo(180f, 340f)
                lineTo(180f, 620f)
                close()
                moveTo(874f, 796f)
                lineTo(720f, 643f)
                lineTo(720f, 780f)
                lineTo(660f, 780f)
                lineTo(660f, 540f)
                lineTo(900f, 540f)
                lineTo(900f, 600f)
                lineTo(762f, 600f)
                lineTo(916f, 754f)
                lineTo(874f, 796f)
                close()
            }
        }.build()
        return _VariableInsert!!
    }

@Suppress("ObjectPropertyName")
private var _VariableInsert: ImageVector? = null
