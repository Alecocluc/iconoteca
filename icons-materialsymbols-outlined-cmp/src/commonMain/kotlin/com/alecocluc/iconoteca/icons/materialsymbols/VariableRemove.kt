package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.VariableRemove: ImageVector
    get() {
        if (_VariableRemove != null) {
            return _VariableRemove!!
        }
        _VariableRemove = ImageVector.Builder(
            name = "VariableRemove",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(611f, 680f)
                lineTo(120f, 680f)
                lineTo(120f, 280f)
                lineTo(840f, 280f)
                lineTo(840f, 451f)
                lineTo(780f, 451f)
                lineTo(780f, 340f)
                lineTo(180f, 340f)
                lineTo(180f, 620f)
                lineTo(611f, 620f)
                lineTo(611f, 680f)
                close()
                moveTo(180f, 620f)
                lineTo(180f, 340f)
                lineTo(180f, 620f)
                close()
                moveTo(671f, 723f)
                lineTo(756f, 638f)
                lineTo(671f, 553f)
                lineTo(713f, 511f)
                lineTo(798f, 596f)
                lineTo(883f, 511f)
                lineTo(925f, 553f)
                lineTo(840f, 638f)
                lineTo(925f, 723f)
                lineTo(883f, 765f)
                lineTo(798f, 680f)
                lineTo(713f, 765f)
                lineTo(671f, 723f)
                close()
            }
        }.build()
        return _VariableRemove!!
    }

@Suppress("ObjectPropertyName")
private var _VariableRemove: ImageVector? = null
