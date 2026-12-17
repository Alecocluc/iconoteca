package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Forum: ImageVector
    get() {
        if (_Forum != null) {
            return _Forum!!
        }
        _Forum = ImageVector.Builder(
            name = "Forum",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(281f, 720f)
                quadTo(267f, 720f, 253.5f, 706f)
                quadTo(240f, 692f, 240f, 678f)
                lineTo(240f, 580f)
                lineTo(740f, 580f)
                lineTo(740f, 240f)
                lineTo(840f, 240f)
                quadTo(854f, 240f, 867f, 254f)
                quadTo(880f, 268f, 880f, 283f)
                lineTo(880f, 879f)
                lineTo(721f, 720f)
                lineTo(281f, 720f)
                close()
                moveTo(80f, 680f)
                lineTo(80f, 122f)
                quadTo(80f, 108f, 93f, 94f)
                quadTo(106f, 80f, 120f, 80f)
                lineTo(639f, 80f)
                quadTo(654f, 80f, 667f, 93.5f)
                quadTo(680f, 107f, 680f, 122f)
                lineTo(680f, 478f)
                quadTo(680f, 492f, 667f, 506f)
                quadTo(654f, 520f, 639f, 520f)
                lineTo(240f, 520f)
                lineTo(80f, 680f)
                close()
            }
        }.build()
        return _Forum!!
    }

@Suppress("ObjectPropertyName")
private var _Forum: ImageVector? = null
