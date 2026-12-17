package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ScreenShare: ImageVector
    get() {
        if (_ScreenShare != null) {
            return _ScreenShare!!
        }
        _ScreenShare = ImageVector.Builder(
            name = "ScreenShare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(333f, 573f)
                lineTo(393f, 573f)
                lineTo(393f, 483f)
                quadTo(393f, 459.2f, 409.1f, 443.1f)
                quadTo(425.2f, 427f, 449f, 427f)
                lineTo(530f, 427f)
                lineTo(530f, 497f)
                lineTo(630f, 397f)
                lineTo(530f, 297f)
                lineTo(530f, 367f)
                lineTo(449f, 367f)
                quadTo(400.67f, 367f, 366.83f, 400.83f)
                quadTo(333f, 434.67f, 333f, 483f)
                lineTo(333f, 573f)
                close()
                moveTo(140f, 720f)
                quadTo(116f, 720f, 98f, 702f)
                quadTo(80f, 684f, 80f, 660f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(140f, 720f)
                close()
                moveTo(140f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                close()
                moveTo(40f, 840f)
                lineTo(40f, 780f)
                lineTo(920f, 780f)
                lineTo(920f, 840f)
                lineTo(40f, 840f)
                close()
            }
        }.build()
        return _ScreenShare!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenShare: ImageVector? = null
