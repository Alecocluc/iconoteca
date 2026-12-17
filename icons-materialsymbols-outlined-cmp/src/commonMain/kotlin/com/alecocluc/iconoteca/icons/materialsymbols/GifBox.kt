package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GifBox: ImageVector
    get() {
        if (_GifBox != null) {
            return _GifBox!!
        }
        _GifBox = ImageVector.Builder(
            name = "GifBox",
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
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(452f, 600f)
                lineTo(500f, 600f)
                lineTo(500f, 360f)
                lineTo(452f, 360f)
                lineTo(452f, 600f)
                close()
                moveTo(274f, 600f)
                lineTo(358f, 600f)
                quadTo(372.45f, 600f, 382.23f, 590.23f)
                quadTo(392f, 580.45f, 392f, 566f)
                lineTo(392f, 480f)
                lineTo(344f, 480f)
                lineTo(344f, 552f)
                lineTo(288f, 552f)
                lineTo(288f, 408f)
                lineTo(392f, 408f)
                lineTo(392f, 394f)
                quadTo(392f, 379.55f, 382.23f, 369.78f)
                quadTo(372.45f, 360f, 358f, 360f)
                lineTo(274f, 360f)
                quadTo(259.55f, 360f, 249.77f, 369.78f)
                quadTo(240f, 379.55f, 240f, 394f)
                lineTo(240f, 566f)
                quadTo(240f, 580.45f, 249.77f, 590.23f)
                quadTo(259.55f, 600f, 274f, 600f)
                close()
                moveTo(560f, 600f)
                lineTo(608f, 600f)
                lineTo(608f, 516f)
                lineTo(678f, 516f)
                lineTo(678f, 468f)
                lineTo(608f, 468f)
                lineTo(608f, 408f)
                lineTo(720f, 408f)
                lineTo(720f, 360f)
                lineTo(560f, 360f)
                lineTo(560f, 600f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _GifBox!!
    }

@Suppress("ObjectPropertyName")
private var _GifBox: ImageVector? = null
