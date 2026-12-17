package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.CodeBlocks: ImageVector
    get() {
        if (_CodeBlocks != null) {
            return _CodeBlocks!!
        }
        _CodeBlocks = ImageVector.Builder(
            name = "CodeBlocks",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(379f, 617f)
                lineTo(423f, 573f)
                lineTo(330f, 480f)
                lineTo(422f, 388f)
                lineTo(378f, 344f)
                lineTo(242f, 480f)
                lineTo(379f, 617f)
                close()
                moveTo(581f, 617f)
                lineTo(718f, 480f)
                lineTo(581f, 343f)
                lineTo(537f, 387f)
                lineTo(630f, 480f)
                lineTo(537f, 573f)
                lineTo(581f, 617f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _CodeBlocks!!
    }

@Suppress("ObjectPropertyName")
private var _CodeBlocks: ImageVector? = null
