package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileArrowRight: ImageVector
    get() {
        if (_MobileArrowRight != null) {
            return _MobileArrowRight!!
        }
        _MobileArrowRight = ImageVector.Builder(
            name = "MobileArrowRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 450f)
                lineTo(310f, 510f)
                lineTo(537f, 510f)
                lineTo(463f, 584f)
                lineTo(505f, 626f)
                lineTo(651f, 480f)
                lineTo(505f, 334f)
                lineTo(463f, 376f)
                lineTo(537f, 450f)
                lineTo(310f, 450f)
                close()
                moveTo(200f, 920f)
                lineTo(200f, 40f)
                lineTo(758f, 40f)
                lineTo(758f, 250f)
                lineTo(800f, 250f)
                lineTo(800f, 423f)
                lineTo(758f, 423f)
                lineTo(758f, 920f)
                lineTo(200f, 920f)
                close()
                moveTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
            }
        }.build()
        return _MobileArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _MobileArrowRight: ImageVector? = null
