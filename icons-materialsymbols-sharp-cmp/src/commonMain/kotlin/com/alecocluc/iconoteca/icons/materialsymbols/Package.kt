package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Package: ImageVector
    get() {
        if (_Package != null) {
            return _Package!!
        }
        _Package = ImageVector.Builder(
            name = "Package",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(380f, 412f)
                lineTo(480f, 362f)
                lineTo(580f, 412f)
                lineTo(580f, 180f)
                lineTo(380f, 180f)
                lineTo(380f, 412f)
                close()
                moveTo(280f, 680f)
                lineTo(280f, 600f)
                lineTo(480f, 600f)
                lineTo(480f, 680f)
                lineTo(280f, 680f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(640f, 180f)
                lineTo(640f, 509f)
                lineTo(480f, 429f)
                lineTo(320f, 509f)
                lineTo(320f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _Package!!
    }

@Suppress("ObjectPropertyName")
private var _Package: ImageVector? = null
