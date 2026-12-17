package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TouchpadMouse: ImageVector
    get() {
        if (_TouchpadMouse != null) {
            return _TouchpadMouse!!
        }
        _TouchpadMouse = ImageVector.Builder(
            name = "TouchpadMouse",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(660f, 880f)
                quadTo(569f, 880f, 504.5f, 815.5f)
                quadTo(440f, 751f, 440f, 660f)
                lineTo(440f, 590f)
                lineTo(880f, 590f)
                lineTo(880f, 660f)
                quadTo(880f, 751f, 816f, 815.5f)
                quadTo(752f, 880f, 660f, 880f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 366f)
                quadTo(840f, 315f, 782.5f, 287.5f)
                quadTo(725f, 260f, 660f, 260f)
                quadTo(543f, 260f, 461.5f, 341.5f)
                quadTo(380f, 423f, 380f, 540f)
                lineTo(380f, 660f)
                quadTo(380f, 697f, 389.5f, 732.5f)
                quadTo(399f, 768f, 417f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(440f, 530f)
                quadTo(444f, 450f, 497.5f, 391.5f)
                quadTo(551f, 333f, 630f, 321f)
                lineTo(630f, 530f)
                lineTo(440f, 530f)
                close()
                moveTo(690f, 530f)
                lineTo(690f, 321f)
                quadTo(769f, 333f, 822.5f, 391.5f)
                quadTo(876f, 450f, 880f, 530f)
                lineTo(690f, 530f)
                close()
            }
        }.build()
        return _TouchpadMouse!!
    }

@Suppress("ObjectPropertyName")
private var _TouchpadMouse: ImageVector? = null
