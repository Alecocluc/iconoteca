package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ComputerSound: ImageVector
    get() {
        if (_ComputerSound != null) {
            return _ComputerSound!!
        }
        _ComputerSound = ImageVector.Builder(
            name = "ComputerSound",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(836f, 720f)
                lineTo(80f, 720f)
                lineTo(80f, 120f)
                lineTo(837f, 120f)
                lineTo(777f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                lineTo(777f, 660f)
                lineTo(836f, 720f)
                close()
                moveTo(747f, 544f)
                lineTo(705f, 503f)
                quadTo(722f, 487f, 731f, 465.5f)
                quadTo(740f, 444f, 740f, 420f)
                quadTo(740f, 395f, 731.5f, 373f)
                quadTo(723f, 351f, 706f, 335f)
                lineTo(747f, 293f)
                quadTo(773f, 319f, 786.5f, 351f)
                quadTo(800f, 383f, 800f, 418f)
                quadTo(800f, 453f, 786.5f, 485.5f)
                quadTo(773f, 518f, 747f, 544f)
                close()
                moveTo(831f, 628f)
                lineTo(790f, 586f)
                quadTo(824f, 552f, 842f, 509f)
                quadTo(860f, 466f, 860f, 420f)
                quadTo(860f, 370f, 839.5f, 327.5f)
                quadTo(819f, 285f, 783f, 258f)
                lineTo(829f, 212f)
                quadTo(873f, 253f, 896.5f, 307f)
                quadTo(920f, 361f, 920f, 421f)
                quadTo(920f, 481f, 897f, 534f)
                quadTo(874f, 587f, 831f, 628f)
                close()
            }
        }.build()
        return _ComputerSound!!
    }

@Suppress("ObjectPropertyName")
private var _ComputerSound: ImageVector? = null
