package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.DeployedCode: ImageVector
    get() {
        if (_DeployedCode != null) {
            return _DeployedCode!!
        }
        _DeployedCode = ImageVector.Builder(
            name = "DeployedCode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 892f)
                lineTo(120f, 685f)
                lineTo(120f, 275f)
                lineTo(480f, 68f)
                lineTo(840f, 275f)
                lineTo(840f, 685f)
                lineTo(480f, 892f)
                close()
                moveTo(450f, 497f)
                lineTo(450f, 806f)
                lineTo(480f, 823f)
                lineTo(510f, 806f)
                lineTo(510f, 496.84f)
                lineTo(780f, 340f)
                lineTo(780f, 310f)
                lineTo(746f, 291f)
                lineTo(480f, 446f)
                lineTo(213f, 291f)
                lineTo(180f, 309.66f)
                lineTo(180f, 341f)
                lineTo(450f, 497f)
                close()
            }
        }.build()
        return _DeployedCode!!
    }

@Suppress("ObjectPropertyName")
private var _DeployedCode: ImageVector? = null
