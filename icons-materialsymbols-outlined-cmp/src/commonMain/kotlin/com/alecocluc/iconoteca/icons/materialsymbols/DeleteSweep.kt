package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.DeleteSweep: ImageVector
    get() {
        if (_DeleteSweep != null) {
            return _DeleteSweep!!
        }
        _DeleteSweep = ImageVector.Builder(
            name = "DeleteSweep",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(600f, 730f)
                lineTo(600f, 670f)
                lineTo(745f, 670f)
                lineTo(745f, 730f)
                lineTo(600f, 730f)
                close()
                moveTo(600f, 362f)
                lineTo(600f, 302f)
                lineTo(880f, 302f)
                lineTo(880f, 362f)
                lineTo(600f, 362f)
                close()
                moveTo(600f, 546f)
                lineTo(600f, 486f)
                lineTo(835f, 486f)
                lineTo(835f, 546f)
                lineTo(600f, 546f)
                close()
                moveTo(125f, 285f)
                lineTo(80f, 285f)
                lineTo(80f, 225f)
                lineTo(250f, 225f)
                lineTo(250f, 180f)
                lineTo(385f, 180f)
                lineTo(385f, 225f)
                lineTo(555f, 225f)
                lineTo(555f, 285f)
                lineTo(510f, 285f)
                lineTo(510f, 700f)
                quadTo(510f, 724f, 492f, 742f)
                quadTo(474f, 760f, 450f, 760f)
                lineTo(185f, 760f)
                quadTo(161f, 760f, 143f, 742f)
                quadTo(125f, 724f, 125f, 700f)
                lineTo(125f, 285f)
                close()
                moveTo(185f, 285f)
                lineTo(185f, 700f)
                lineTo(450f, 700f)
                lineTo(450f, 285f)
                lineTo(185f, 285f)
                close()
                moveTo(185f, 285f)
                lineTo(185f, 700f)
                lineTo(185f, 285f)
                close()
            }
        }.build()
        return _DeleteSweep!!
    }

@Suppress("ObjectPropertyName")
private var _DeleteSweep: ImageVector? = null
