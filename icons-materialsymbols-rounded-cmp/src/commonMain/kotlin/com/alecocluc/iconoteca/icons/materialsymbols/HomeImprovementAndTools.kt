package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HomeImprovementAndTools: ImageVector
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
                moveTo(469f, 866f)
                quadTo(464f, 864f, 459f, 859f)
                lineTo(381f, 781f)
                quadTo(373f, 773f, 368f, 761.5f)
                quadTo(363f, 750f, 363f, 738f)
                lineTo(363f, 258f)
                lineTo(273f, 127f)
                quadTo(262f, 112f, 270.5f, 96f)
                quadTo(279f, 80f, 297f, 80f)
                lineTo(663f, 80f)
                quadTo(681f, 80f, 689.5f, 96f)
                quadTo(698f, 112f, 687f, 127f)
                lineTo(597f, 258f)
                lineTo(597f, 738f)
                quadTo(597f, 750f, 592f, 761.5f)
                quadTo(587f, 773f, 579f, 781f)
                lineTo(501f, 859f)
                quadTo(496f, 864f, 491f, 866f)
                quadTo(486f, 868f, 480f, 868f)
                quadTo(474f, 868f, 469f, 866f)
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
