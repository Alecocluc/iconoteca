package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BreakingNews: ImageVector
    get() {
        if (_BreakingNews != null) {
            return _BreakingNews!!
        }
        _BreakingNews = ImageVector.Builder(
            name = "BreakingNews",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(282f, 669f)
                quadTo(291f, 660f, 291f, 648f)
                quadTo(291f, 636f, 282f, 627f)
                quadTo(273f, 618f, 261f, 618f)
                quadTo(249f, 618f, 240f, 627f)
                quadTo(231f, 636f, 231f, 648f)
                quadTo(231f, 660f, 240f, 669f)
                quadTo(249f, 678f, 261f, 678f)
                quadTo(273f, 678f, 282f, 669f)
                close()
                moveTo(231f, 508f)
                lineTo(291f, 508f)
                lineTo(291f, 277f)
                lineTo(231f, 277f)
                lineTo(231f, 508f)
                close()
                moveTo(450f, 683f)
                lineTo(729f, 683f)
                lineTo(729f, 623f)
                lineTo(450f, 623f)
                lineTo(450f, 683f)
                close()
                moveTo(450f, 508f)
                lineTo(729f, 508f)
                lineTo(729f, 448f)
                lineTo(450f, 448f)
                lineTo(450f, 508f)
                close()
                moveTo(450f, 337f)
                lineTo(729f, 337f)
                lineTo(729f, 277f)
                lineTo(450f, 277f)
                lineTo(450f, 337f)
                close()
                moveTo(132f, 840f)
                quadTo(108f, 840f, 90f, 822f)
                quadTo(72f, 804f, 72f, 780f)
                lineTo(72f, 180f)
                quadTo(72f, 156f, 90f, 138f)
                quadTo(108f, 120f, 132f, 120f)
                lineTo(828f, 120f)
                quadTo(852f, 120f, 870f, 138f)
                quadTo(888f, 156f, 888f, 180f)
                lineTo(888f, 780f)
                quadTo(888f, 804f, 870f, 822f)
                quadTo(852f, 840f, 828f, 840f)
                lineTo(132f, 840f)
                close()
                moveTo(132f, 780f)
                lineTo(828f, 780f)
                lineTo(828f, 180f)
                lineTo(132f, 180f)
                lineTo(132f, 780f)
                close()
                moveTo(132f, 780f)
                lineTo(132f, 180f)
                lineTo(132f, 780f)
                close()
            }
        }.build()
        return _BreakingNews!!
    }

@Suppress("ObjectPropertyName")
private var _BreakingNews: ImageVector? = null
