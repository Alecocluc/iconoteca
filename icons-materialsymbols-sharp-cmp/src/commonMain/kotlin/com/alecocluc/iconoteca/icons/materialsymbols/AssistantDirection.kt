package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.AssistantDirection: ImageVector
    get() {
        if (_AssistantDirection != null) {
            return _AssistantDirection!!
        }
        _AssistantDirection = ImageVector.Builder(
            name = "AssistantDirection",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(482f, 919f)
                quadTo(391f, 919f, 311f, 884f)
                quadTo(231f, 849f, 171f, 789f)
                quadTo(111f, 729f, 76f, 649f)
                quadTo(41f, 569f, 41f, 478f)
                quadTo(41f, 388f, 76f, 308f)
                quadTo(111f, 228f, 171f, 168f)
                quadTo(231f, 108f, 311f, 73.5f)
                quadTo(391f, 39f, 482f, 39f)
                quadTo(572f, 39f, 652f, 73.5f)
                quadTo(732f, 108f, 792f, 168f)
                quadTo(852f, 228f, 886.5f, 308f)
                quadTo(921f, 388f, 921f, 478f)
                quadTo(921f, 569f, 886.5f, 649f)
                quadTo(852f, 729f, 792f, 789f)
                quadTo(732f, 849f, 652f, 884f)
                quadTo(572f, 919f, 482f, 919f)
                close()
                moveTo(481f, 479f)
                close()
                moveTo(478f, 792f)
                lineTo(799f, 478f)
                lineTo(478f, 165f)
                lineTo(165f, 478f)
                lineTo(478f, 792f)
                close()
                moveTo(322f, 590f)
                lineTo(322f, 406f)
                lineTo(564f, 406f)
                lineTo(505f, 347f)
                lineTo(548f, 305f)
                lineTo(677f, 434f)
                lineTo(543f, 570f)
                lineTo(500f, 528f)
                lineTo(562f, 466f)
                lineTo(382f, 466f)
                lineTo(382f, 590f)
                lineTo(322f, 590f)
                close()
                moveTo(482f, 859f)
                quadTo(640f, 859f, 750.5f, 748f)
                quadTo(861f, 637f, 861f, 478f)
                quadTo(861f, 320f, 750.5f, 209.5f)
                quadTo(640f, 99f, 482f, 99f)
                quadTo(323f, 99f, 212f, 209.5f)
                quadTo(101f, 320f, 101f, 478f)
                quadTo(101f, 637f, 212f, 748f)
                quadTo(323f, 859f, 482f, 859f)
                close()
            }
        }.build()
        return _AssistantDirection!!
    }

@Suppress("ObjectPropertyName")
private var _AssistantDirection: ImageVector? = null
