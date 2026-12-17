package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileArrowUpRight: ImageVector
    get() {
        if (_MobileArrowUpRight != null) {
            return _MobileArrowUpRight!!
        }
        _MobileArrowUpRight = ImageVector.Builder(
            name = "MobileArrowUpRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(385f, 618f)
                lineTo(540f, 463f)
                lineTo(540f, 576f)
                lineTo(600f, 576f)
                lineTo(600f, 360f)
                lineTo(384f, 360f)
                lineTo(384f, 420f)
                lineTo(498f, 420f)
                lineTo(343f, 575f)
                lineTo(385f, 618f)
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
        return _MobileArrowUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _MobileArrowUpRight: ImageVector? = null
