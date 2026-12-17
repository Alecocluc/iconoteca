package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.TabInactive: ImageVector
    get() {
        if (_TabInactive != null) {
            return _TabInactive!!
        }
        _TabInactive = ImageVector.Builder(
            name = "TabInactive",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 880f)
                lineTo(250f, 710f)
                lineTo(80f, 710f)
                lineTo(80f, 575f)
                lineTo(140f, 575f)
                lineTo(140f, 650f)
                lineTo(250f, 650f)
                lineTo(250f, 250f)
                lineTo(650f, 250f)
                lineTo(650f, 140f)
                lineTo(575f, 140f)
                lineTo(575f, 80f)
                lineTo(710f, 80f)
                lineTo(710f, 250f)
                lineTo(880f, 250f)
                lineTo(880f, 880f)
                lineTo(250f, 880f)
                close()
                moveTo(310f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 310f)
                lineTo(310f, 310f)
                lineTo(310f, 820f)
                close()
                moveTo(310f, 820f)
                lineTo(310f, 310f)
                lineTo(310f, 820f)
                close()
                moveTo(80f, 475f)
                lineTo(80f, 315f)
                lineTo(140f, 315f)
                lineTo(140f, 475f)
                lineTo(80f, 475f)
                close()
                moveTo(80f, 215f)
                lineTo(80f, 80f)
                lineTo(215f, 80f)
                lineTo(215f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 215f)
                lineTo(80f, 215f)
                close()
                moveTo(315f, 140f)
                lineTo(315f, 80f)
                lineTo(475f, 80f)
                lineTo(475f, 140f)
                lineTo(315f, 140f)
                close()
            }
        }.build()
        return _TabInactive!!
    }

@Suppress("ObjectPropertyName")
private var _TabInactive: ImageVector? = null
