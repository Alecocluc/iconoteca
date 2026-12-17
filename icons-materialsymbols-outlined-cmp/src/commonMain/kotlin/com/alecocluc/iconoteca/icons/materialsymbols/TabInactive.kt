package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TabInactive: ImageVector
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
                moveTo(310f, 880f)
                quadTo(286f, 880f, 268f, 862f)
                quadTo(250f, 844f, 250f, 820f)
                lineTo(250f, 710f)
                lineTo(140f, 710f)
                quadTo(116f, 710f, 98f, 692f)
                quadTo(80f, 674f, 80f, 650f)
                lineTo(80f, 575f)
                lineTo(140f, 575f)
                lineTo(140f, 650f)
                lineTo(250f, 650f)
                lineTo(250f, 310f)
                quadTo(250f, 286f, 268f, 268f)
                quadTo(286f, 250f, 310f, 250f)
                lineTo(650f, 250f)
                lineTo(650f, 140f)
                lineTo(575f, 140f)
                lineTo(575f, 80f)
                lineTo(650f, 80f)
                quadTo(674f, 80f, 692f, 98f)
                quadTo(710f, 116f, 710f, 140f)
                lineTo(710f, 250f)
                lineTo(820f, 250f)
                quadTo(844f, 250f, 862f, 268f)
                quadTo(880f, 286f, 880f, 310f)
                lineTo(880f, 820f)
                quadTo(880f, 844f, 862f, 862f)
                quadTo(844f, 880f, 820f, 880f)
                lineTo(310f, 880f)
                close()
                moveTo(310f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 310f)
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
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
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
                moveTo(310f, 820f)
                lineTo(310f, 310f)
                lineTo(310f, 820f)
                close()
            }
        }.build()
        return _TabInactive!!
    }

@Suppress("ObjectPropertyName")
private var _TabInactive: ImageVector? = null
