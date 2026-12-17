package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ToolsFlatHead: ImageVector
    get() {
        if (_ToolsFlatHead != null) {
            return _ToolsFlatHead!!
        }
        _ToolsFlatHead = ImageVector.Builder(
            name = "ToolsFlatHead",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 840f)
                lineTo(320f, 780f)
                lineTo(640f, 780f)
                lineTo(640f, 840f)
                lineTo(320f, 840f)
                close()
                moveTo(320f, 720f)
                lineTo(280f, 440f)
                lineTo(360f, 120f)
                lineTo(600f, 120f)
                lineTo(680f, 440f)
                lineTo(640f, 720f)
                lineTo(320f, 720f)
                close()
                moveTo(372f, 660f)
                lineTo(588f, 660f)
                lineTo(615f, 470f)
                lineTo(344f, 470f)
                lineTo(372f, 660f)
                close()
                moveTo(349f, 410f)
                lineTo(611f, 410f)
                lineTo(554f, 180f)
                lineTo(406f, 180f)
                lineTo(349f, 410f)
                close()
                moveTo(588f, 660f)
                lineTo(372f, 660f)
                lineTo(588f, 660f)
                close()
            }
        }.build()
        return _ToolsFlatHead!!
    }

@Suppress("ObjectPropertyName")
private var _ToolsFlatHead: ImageVector? = null
