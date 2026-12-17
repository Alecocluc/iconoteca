package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Http: ImageVector
    get() {
        if (_Http != null) {
            return _Http!!
        }
        _Http = ImageVector.Builder(
            name = "Http",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 600f)
                lineTo(40f, 360f)
                lineTo(88f, 360f)
                lineTo(88f, 445f)
                lineTo(203f, 445f)
                lineTo(203f, 360f)
                lineTo(251f, 360f)
                lineTo(251f, 600f)
                lineTo(203f, 600f)
                lineTo(203f, 493f)
                lineTo(88f, 493f)
                lineTo(88f, 600f)
                lineTo(40f, 600f)
                close()
                moveTo(353f, 600f)
                lineTo(353f, 408f)
                lineTo(273f, 408f)
                lineTo(273f, 360f)
                lineTo(481f, 360f)
                lineTo(481f, 408f)
                lineTo(401f, 408f)
                lineTo(401f, 600f)
                lineTo(353f, 600f)
                close()
                moveTo(583f, 600f)
                lineTo(583f, 408f)
                lineTo(503f, 408f)
                lineTo(503f, 360f)
                lineTo(711f, 360f)
                lineTo(711f, 408f)
                lineTo(631f, 408f)
                lineTo(631f, 600f)
                lineTo(583f, 600f)
                close()
                moveTo(733f, 600f)
                lineTo(733f, 360f)
                lineTo(871f, 360f)
                quadTo(894f, 360f, 907f, 373f)
                quadTo(920f, 386f, 920f, 409f)
                lineTo(920f, 467f)
                quadTo(920f, 490f, 907f, 502.5f)
                quadTo(894f, 515f, 871f, 515f)
                lineTo(781f, 515f)
                lineTo(781f, 600f)
                lineTo(733f, 600f)
                close()
                moveTo(781f, 467f)
                lineTo(872f, 467f)
                lineTo(872f, 408f)
                lineTo(781f, 408f)
                lineTo(781f, 467f)
                close()
            }
        }.build()
        return _Http!!
    }

@Suppress("ObjectPropertyName")
private var _Http: ImageVector? = null
