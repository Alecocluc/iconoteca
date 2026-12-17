package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ComputerArrowUp: ImageVector
    get() {
        if (_ComputerArrowUp != null) {
            return _ComputerArrowUp!!
        }
        _ComputerArrowUp = ImageVector.Builder(
            name = "ComputerArrowUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 590f)
                lineTo(510f, 590f)
                lineTo(510f, 363f)
                lineTo(584f, 437f)
                lineTo(626f, 395f)
                lineTo(480f, 249f)
                lineTo(334f, 395f)
                lineTo(376f, 437f)
                lineTo(450f, 363f)
                lineTo(450f, 590f)
                close()
                moveTo(40f, 840f)
                lineTo(40f, 780f)
                lineTo(920f, 780f)
                lineTo(920f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(80f, 720f)
                lineTo(80f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 720f)
                lineTo(80f, 720f)
                close()
                moveTo(140f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _ComputerArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _ComputerArrowUp: ImageVector? = null
