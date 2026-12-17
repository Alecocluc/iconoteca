package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.StackedEmail: ImageVector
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
                moveTo(160f, 720f)
                lineTo(160f, 120f)
                lineTo(920f, 120f)
                lineTo(920f, 720f)
                lineTo(160f, 720f)
                close()
                moveTo(540f, 515f)
                lineTo(220f, 254f)
                lineTo(220f, 660f)
                lineTo(860f, 660f)
                lineTo(860f, 254f)
                lineTo(540f, 515f)
                close()
                moveTo(540f, 441f)
                lineTo(860f, 180f)
                lineTo(220f, 180f)
                lineTo(540f, 441f)
                close()
                moveTo(40f, 840f)
                lineTo(40f, 221f)
                lineTo(100f, 221f)
                lineTo(100f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(860f, 180f)
                lineTo(220f, 180f)
                lineTo(860f, 180f)
                close()
            }
        }.build()
        return _StackedEmail!!
    }

@Suppress("ObjectPropertyName")
private var _StackedEmail: ImageVector? = null
