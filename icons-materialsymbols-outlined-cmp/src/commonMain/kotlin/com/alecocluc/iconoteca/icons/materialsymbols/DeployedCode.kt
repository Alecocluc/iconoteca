package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.DeployedCode: ImageVector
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
                moveTo(450f, 806f)
                lineTo(450f, 497f)
                lineTo(180f, 341f)
                lineTo(180f, 650f)
                lineTo(450f, 806f)
                close()
                moveTo(510f, 806f)
                lineTo(780f, 650f)
                lineTo(780f, 340f)
                lineTo(510f, 496.84f)
                lineTo(510f, 806f)
                close()
                moveTo(480f, 446f)
                lineTo(746f, 291f)
                lineTo(480f, 137f)
                lineTo(213f, 291f)
                lineTo(480f, 446f)
                close()
                moveTo(150f, 702f)
                quadTo(135.75f, 693.57f, 127.88f, 679.79f)
                quadTo(120f, 666f, 120f, 650f)
                lineTo(120f, 310f)
                quadTo(120f, 294f, 127.88f, 280.21f)
                quadTo(135.75f, 266.43f, 150f, 258f)
                lineTo(450f, 85f)
                quadTo(464.33f, 77f, 480.16f, 77f)
                quadTo(496f, 77f, 510f, 85f)
                lineTo(810f, 258f)
                quadTo(824.25f, 266.43f, 832.13f, 280.21f)
                quadTo(840f, 294f, 840f, 310f)
                lineTo(840f, 650f)
                quadTo(840f, 666f, 832.13f, 679.79f)
                quadTo(824.25f, 693.57f, 810f, 702f)
                lineTo(510f, 875f)
                quadTo(495.67f, 883f, 479.84f, 883f)
                quadTo(464f, 883f, 450f, 875f)
                lineTo(150f, 702f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _DeployedCode!!
    }

@Suppress("ObjectPropertyName")
private var _DeployedCode: ImageVector? = null
