package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Blender: ImageVector
    get() {
        if (_Blender != null) {
            return _Blender!!
        }
        _Blender = ImageVector.Builder(
            name = "Blender",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 880f)
                lineTo(240f, 694f)
                lineTo(328f, 617f)
                lineTo(295f, 427f)
                lineTo(120f, 427f)
                lineTo(120f, 120f)
                lineTo(392f, 120f)
                lineTo(392f, 80f)
                lineTo(558f, 80f)
                lineTo(558f, 120f)
                lineTo(719f, 120f)
                lineTo(632f, 617f)
                lineTo(720f, 694f)
                lineTo(720f, 880f)
                lineTo(240f, 880f)
                close()
                moveTo(284f, 367f)
                lineTo(252f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 367f)
                lineTo(284f, 367f)
                close()
                moveTo(508.5f, 748.5f)
                quadTo(520f, 737f, 520f, 720f)
                quadTo(520f, 703f, 508.5f, 691.5f)
                quadTo(497f, 680f, 480f, 680f)
                quadTo(463f, 680f, 451.5f, 691.5f)
                quadTo(440f, 703f, 440f, 720f)
                quadTo(440f, 737f, 451.5f, 748.5f)
                quadTo(463f, 760f, 480f, 760f)
                quadTo(497f, 760f, 508.5f, 748.5f)
                close()
                moveTo(382f, 580f)
                lineTo(578f, 580f)
                lineTo(648f, 180f)
                lineTo(312f, 180f)
                lineTo(382f, 580f)
                close()
                moveTo(300f, 820f)
                lineTo(660f, 820f)
                lineTo(660f, 721f)
                lineTo(567f, 640f)
                lineTo(393f, 640f)
                lineTo(300f, 721f)
                lineTo(300f, 820f)
                close()
                moveTo(480f, 730f)
                close()
            }
        }.build()
        return _Blender!!
    }

@Suppress("ObjectPropertyName")
private var _Blender: ImageVector? = null
