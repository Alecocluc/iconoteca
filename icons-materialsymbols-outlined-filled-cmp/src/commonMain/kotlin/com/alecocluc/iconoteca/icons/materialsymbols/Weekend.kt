package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Weekend: ImageVector
    get() {
        if (_Weekend != null) {
            return _Weekend!!
        }
        _Weekend = ImageVector.Builder(
            name = "Weekend",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 800f)
                quadTo(100f, 800f, 70f, 768.5f)
                quadTo(40f, 737f, 40f, 692f)
                lineTo(40f, 452f)
                quadTo(40f, 421f, 60.5f, 398.5f)
                quadTo(81f, 376f, 111f, 376f)
                quadTo(141f, 376f, 161.5f, 398.5f)
                quadTo(182f, 421f, 182f, 452f)
                lineTo(182f, 631f)
                lineTo(778f, 631f)
                lineTo(778f, 452f)
                quadTo(778f, 421f, 798.5f, 398.5f)
                quadTo(819f, 376f, 849f, 376f)
                quadTo(879f, 376f, 899.5f, 398.5f)
                quadTo(920f, 421f, 920f, 452f)
                lineTo(920f, 692f)
                quadTo(920f, 737f, 890.5f, 768.5f)
                quadTo(861f, 800f, 817f, 800f)
                lineTo(144f, 800f)
                close()
                moveTo(242f, 571f)
                lineTo(242f, 452f)
                quadTo(242f, 409f, 217f, 374f)
                quadTo(192f, 339f, 152f, 321f)
                lineTo(152f, 269f)
                quadTo(152f, 224f, 182f, 192f)
                quadTo(212f, 160f, 256f, 160f)
                lineTo(705f, 160f)
                quadTo(749f, 160f, 778.5f, 192f)
                quadTo(808f, 224f, 808f, 269f)
                lineTo(808f, 321f)
                quadTo(767f, 337f, 742.5f, 372.5f)
                quadTo(718f, 408f, 718f, 452f)
                lineTo(718f, 571f)
                lineTo(242f, 571f)
                close()
            }
        }.build()
        return _Weekend!!
    }

@Suppress("ObjectPropertyName")
private var _Weekend: ImageVector? = null
