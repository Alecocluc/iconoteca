package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HomeImprovementAndTools: ImageVector
    get() {
        if (_HomeImprovementAndTools != null) {
            return _HomeImprovementAndTools!!
        }
        _HomeImprovementAndTools = ImageVector.Builder(
            name = "HomeImprovementAndTools",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 80f)
                lineTo(720f, 80f)
                lineTo(597f, 258f)
                lineTo(597f, 763f)
                lineTo(480f, 880f)
                lineTo(363f, 763f)
                lineTo(363f, 258f)
                lineTo(240f, 80f)
                close()
                moveTo(423f, 409f)
                lineTo(537f, 409f)
                lineTo(537f, 231f)
                lineTo(600f, 140f)
                lineTo(360f, 140f)
                lineTo(423f, 231f)
                lineTo(423f, 409f)
                close()
                moveTo(537f, 469f)
                lineTo(423f, 469f)
                lineTo(423f, 587f)
                lineTo(537f, 587f)
                lineTo(537f, 469f)
                close()
                moveTo(537f, 730f)
                lineTo(537f, 647f)
                lineTo(423f, 647f)
                lineTo(423f, 730f)
                lineTo(480f, 787f)
                lineTo(537f, 730f)
                close()
                moveTo(480f, 409f)
                close()
                moveTo(480f, 587f)
                close()
                moveTo(480f, 409f)
                close()
                moveTo(480f, 469f)
                close()
                moveTo(480f, 647f)
                close()
            }
        }.build()
        return _HomeImprovementAndTools!!
    }

@Suppress("ObjectPropertyName")
private var _HomeImprovementAndTools: ImageVector? = null
