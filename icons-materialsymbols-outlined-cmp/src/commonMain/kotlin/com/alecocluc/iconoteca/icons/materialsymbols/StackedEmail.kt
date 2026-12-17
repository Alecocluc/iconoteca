package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.StackedEmail: ImageVector
    get() {
        if (_StackedEmail != null) {
            return _StackedEmail!!
        }
        _StackedEmail = ImageVector.Builder(
            name = "StackedEmail",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 720f)
                quadTo(196f, 720f, 178f, 701.5f)
                quadTo(160f, 683f, 160f, 660f)
                lineTo(160f, 180f)
                quadTo(160f, 156f, 178f, 138f)
                quadTo(196f, 120f, 220f, 120f)
                lineTo(860f, 120f)
                quadTo(884f, 120f, 902f, 138f)
                quadTo(920f, 156f, 920f, 180f)
                lineTo(920f, 660f)
                quadTo(920f, 683f, 902f, 701.5f)
                quadTo(884f, 720f, 860f, 720f)
                lineTo(220f, 720f)
                close()
                moveTo(540f, 520f)
                lineTo(220f, 254f)
                lineTo(220f, 660f)
                lineTo(860f, 660f)
                lineTo(860f, 254f)
                lineTo(540f, 520f)
                close()
                moveTo(540f, 441f)
                lineTo(855f, 180f)
                lineTo(225f, 180f)
                lineTo(540f, 441f)
                close()
                moveTo(100f, 840f)
                quadTo(76f, 840f, 58f, 821.5f)
                quadTo(40f, 803f, 40f, 780f)
                lineTo(40f, 221f)
                lineTo(100f, 221f)
                lineTo(100f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 840f)
                lineTo(100f, 840f)
                close()
                moveTo(860f, 254f)
                lineTo(860f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 254f)
                lineTo(220f, 180f)
                lineTo(860f, 180f)
                lineTo(860f, 254f)
                close()
            }
        }.build()
        return _StackedEmail!!
    }

@Suppress("ObjectPropertyName")
private var _StackedEmail: ImageVector? = null
