package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PostAdd: ImageVector
    get() {
        if (_PostAdd != null) {
            return _PostAdd!!
        }
        _PostAdd = ImageVector.Builder(
            name = "PostAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(574f, 120f)
                lineTo(574f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 386f)
                lineTo(840f, 386f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(321f, 683f)
                lineTo(321f, 623f)
                lineTo(640f, 623f)
                lineTo(640f, 683f)
                lineTo(321f, 683f)
                close()
                moveTo(321f, 556f)
                lineTo(321f, 496f)
                lineTo(640f, 496f)
                lineTo(640f, 556f)
                lineTo(321f, 556f)
                close()
                moveTo(321f, 429f)
                lineTo(321f, 369f)
                lineTo(640f, 369f)
                lineTo(640f, 429f)
                lineTo(321f, 429f)
                close()
                moveTo(692f, 356f)
                lineTo(692f, 268f)
                lineTo(604f, 268f)
                lineTo(604f, 208f)
                lineTo(692f, 208f)
                lineTo(692f, 120f)
                lineTo(752f, 120f)
                lineTo(752f, 208f)
                lineTo(840f, 208f)
                lineTo(840f, 268f)
                lineTo(752f, 268f)
                lineTo(752f, 356f)
                lineTo(692f, 356f)
                close()
            }
        }.build()
        return _PostAdd!!
    }

@Suppress("ObjectPropertyName")
private var _PostAdd: ImageVector? = null
