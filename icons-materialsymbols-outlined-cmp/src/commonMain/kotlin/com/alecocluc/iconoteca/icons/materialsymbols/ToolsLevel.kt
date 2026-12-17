package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ToolsLevel: ImageVector
    get() {
        if (_ToolsLevel != null) {
            return _ToolsLevel!!
        }
        _ToolsLevel = ImageVector.Builder(
            name = "ToolsLevel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 680f)
                quadTo(115.25f, 680f, 97.63f, 662.37f)
                quadTo(80f, 644.75f, 80f, 620f)
                lineTo(80f, 340f)
                quadTo(80f, 315.25f, 97.63f, 297.62f)
                quadTo(115.25f, 280f, 140f, 280f)
                lineTo(820f, 280f)
                quadTo(844.75f, 280f, 862.38f, 297.62f)
                quadTo(880f, 315.25f, 880f, 340f)
                lineTo(880f, 620f)
                quadTo(880f, 644.75f, 862.38f, 662.37f)
                quadTo(844.75f, 680f, 820f, 680f)
                lineTo(140f, 680f)
                close()
                moveTo(140f, 620f)
                lineTo(820f, 620f)
                lineTo(820f, 340f)
                lineTo(694f, 340f)
                quadTo(706f, 357f, 713f, 377.54f)
                quadTo(720f, 398.09f, 720f, 420f)
                quadTo(720f, 477f, 678.5f, 518.5f)
                quadTo(637f, 560f, 580f, 560f)
                lineTo(380f, 560f)
                quadTo(323f, 560f, 281.5f, 518.5f)
                quadTo(240f, 477f, 240f, 420f)
                quadTo(240f, 398.09f, 247f, 377.54f)
                quadTo(254f, 357f, 266f, 340f)
                lineTo(140f, 340f)
                lineTo(140f, 620f)
                close()
                moveTo(380f, 500f)
                lineTo(450f, 500f)
                lineTo(450f, 340f)
                lineTo(380f, 340f)
                quadTo(348f, 340f, 324f, 364f)
                quadTo(300f, 388f, 300f, 420f)
                quadTo(300f, 452f, 324f, 476f)
                quadTo(348f, 500f, 380f, 500f)
                close()
                moveTo(510f, 500f)
                lineTo(580f, 500f)
                quadTo(612f, 500f, 636f, 476f)
                quadTo(660f, 452f, 660f, 420f)
                quadTo(660f, 388f, 636f, 364f)
                quadTo(612f, 340f, 580f, 340f)
                lineTo(510f, 340f)
                lineTo(510f, 500f)
                close()
                moveTo(820f, 620f)
                lineTo(140f, 620f)
                lineTo(820f, 620f)
                close()
            }
        }.build()
        return _ToolsLevel!!
    }

@Suppress("ObjectPropertyName")
private var _ToolsLevel: ImageVector? = null
