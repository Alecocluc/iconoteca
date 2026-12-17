package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ResizeWindow: ImageVector
    get() {
        if (_ResizeWindow != null) {
            return _ResizeWindow!!
        }
        _ResizeWindow = ImageVector.Builder(
            name = "ResizeWindow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(819f, 819f)
                quadTo(810f, 828f, 798f, 828f)
                quadTo(786f, 828f, 777f, 819f)
                lineTo(141f, 183f)
                quadTo(132f, 174f, 132.5f, 162.5f)
                quadTo(133f, 151f, 142f, 142f)
                quadTo(151f, 133f, 163f, 133f)
                quadTo(175f, 133f, 184f, 142f)
                lineTo(819f, 777f)
                quadTo(828f, 786f, 828f, 798f)
                quadTo(828f, 810f, 819f, 819f)
                close()
                moveTo(400f, 819f)
                quadTo(391f, 828f, 379f, 827.5f)
                quadTo(367f, 827f, 358f, 818f)
                lineTo(141f, 601f)
                quadTo(132f, 592f, 132.5f, 580.5f)
                quadTo(133f, 569f, 142f, 560f)
                quadTo(151f, 551f, 163f, 551f)
                quadTo(175f, 551f, 184f, 560f)
                lineTo(400f, 776f)
                quadTo(409f, 785f, 409f, 797.5f)
                quadTo(409f, 810f, 400f, 819f)
                close()
            }
        }.build()
        return _ResizeWindow!!
    }

@Suppress("ObjectPropertyName")
private var _ResizeWindow: ImageVector? = null
