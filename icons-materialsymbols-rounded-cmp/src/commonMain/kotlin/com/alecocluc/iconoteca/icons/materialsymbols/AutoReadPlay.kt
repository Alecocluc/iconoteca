package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AutoReadPlay: ImageVector
    get() {
        if (_AutoReadPlay != null) {
            return _AutoReadPlay!!
        }
        _AutoReadPlay = ImageVector.Builder(
            name = "AutoReadPlay",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(442f, 525f)
                lineTo(600f, 419f)
                quadTo(610f, 412.2f, 610f, 400.1f)
                quadTo(610f, 388f, 600f, 381f)
                lineTo(442f, 275f)
                quadTo(431f, 267f, 419f, 273.56f)
                quadTo(407f, 280.11f, 407f, 294f)
                lineTo(407f, 507f)
                quadTo(407f, 521f, 419f, 527f)
                quadTo(431f, 533f, 442f, 525f)
                close()
                moveTo(240f, 720f)
                lineTo(131f, 829f)
                quadTo(117f, 843f, 98.5f, 835.34f)
                quadTo(80f, 827.69f, 80f, 808f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(240f, 720f)
                close()
                moveTo(214f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 140f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _AutoReadPlay!!
    }

@Suppress("ObjectPropertyName")
private var _AutoReadPlay: ImageVector? = null
