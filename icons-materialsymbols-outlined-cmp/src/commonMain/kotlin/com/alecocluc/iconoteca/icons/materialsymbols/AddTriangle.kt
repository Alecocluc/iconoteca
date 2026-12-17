package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AddTriangle: ImageVector
    get() {
        if (_AddTriangle != null) {
            return _AddTriangle!!
        }
        _AddTriangle = ImageVector.Builder(
            name = "AddTriangle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 800f)
                lineTo(480f, 40f)
                lineTo(920f, 800f)
                lineTo(40f, 800f)
                close()
                moveTo(144f, 740f)
                lineTo(816f, 740f)
                lineTo(480f, 160f)
                lineTo(144f, 740f)
                close()
                moveTo(450f, 660f)
                lineTo(510f, 660f)
                lineTo(510f, 577f)
                lineTo(594f, 577f)
                lineTo(594f, 517f)
                lineTo(510f, 517f)
                lineTo(510f, 433f)
                lineTo(450f, 433f)
                lineTo(450f, 517f)
                lineTo(366f, 517f)
                lineTo(366f, 577f)
                lineTo(450f, 577f)
                lineTo(450f, 660f)
                close()
                moveTo(480f, 547f)
                close()
            }
        }.build()
        return _AddTriangle!!
    }

@Suppress("ObjectPropertyName")
private var _AddTriangle: ImageVector? = null
