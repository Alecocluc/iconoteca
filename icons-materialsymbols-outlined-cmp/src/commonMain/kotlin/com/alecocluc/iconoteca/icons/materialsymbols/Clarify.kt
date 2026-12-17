package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Clarify: ImageVector
    get() {
        if (_Clarify != null) {
            return _Clarify!!
        }
        _Clarify = ImageVector.Builder(
            name = "Clarify",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 660f)
                lineTo(520f, 660f)
                lineTo(520f, 600f)
                lineTo(260f, 600f)
                lineTo(260f, 660f)
                close()
                moveTo(640f, 660f)
                lineTo(700f, 660f)
                lineTo(700f, 300f)
                lineTo(640f, 300f)
                lineTo(640f, 660f)
                close()
                moveTo(260f, 510f)
                lineTo(520f, 510f)
                lineTo(520f, 450f)
                lineTo(260f, 450f)
                lineTo(260f, 510f)
                close()
                moveTo(260f, 360f)
                lineTo(520f, 360f)
                lineTo(520f, 300f)
                lineTo(260f, 300f)
                lineTo(260f, 360f)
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
        return _Clarify!!
    }

@Suppress("ObjectPropertyName")
private var _Clarify: ImageVector? = null
