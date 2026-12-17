package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.AddDiamond: ImageVector
    get() {
        if (_AddDiamond != null) {
            return _AddDiamond!!
        }
        _AddDiamond = ImageVector.Builder(
            name = "AddDiamond",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 637f)
                lineTo(510f, 637f)
                lineTo(510f, 511f)
                lineTo(637f, 511f)
                lineTo(637f, 451f)
                lineTo(510f, 451f)
                lineTo(510f, 324f)
                lineTo(450f, 324f)
                lineTo(450f, 451f)
                lineTo(324f, 451f)
                lineTo(324f, 511f)
                lineTo(450f, 511f)
                lineTo(450f, 637f)
                close()
                moveTo(480f, 905f)
                lineTo(56f, 481f)
                lineTo(480f, 56f)
                lineTo(905f, 481f)
                lineTo(480f, 905f)
                close()
                moveTo(480f, 820f)
                lineTo(820f, 481f)
                lineTo(480f, 141f)
                lineTo(141f, 481f)
                lineTo(480f, 820f)
                close()
                moveTo(481f, 480f)
                close()
            }
        }.build()
        return _AddDiamond!!
    }

@Suppress("ObjectPropertyName")
private var _AddDiamond: ImageVector? = null
