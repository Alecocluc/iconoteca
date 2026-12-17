package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ComputerSound: ImageVector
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
                lineTo(140f, 720f)
                quadTo(116f, 720f, 98f, 702f)
                quadTo(80f, 684f, 80f, 660f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(837f, 120f)
                lineTo(777f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                lineTo(777f, 660f)
                lineTo(836f, 720f)
                close()
                moveTo(747f, 544f)
                lineTo(705f, 502f)
                quadTo(721.8f, 485.7f, 730.9f, 464.21f)
                quadTo(740f, 442.71f, 740f, 419f)
                quadTo(740f, 394f, 731.5f, 372.5f)
                quadTo(723f, 351f, 706f, 335f)
                lineTo(747f, 293f)
                quadTo(773f, 319f, 786.5f, 351.14f)
                quadTo(800f, 383.28f, 800f, 418.14f)
                quadTo(800f, 453f, 786.47f, 485.74f)
                quadTo(772.94f, 518.48f, 747f, 544f)
                close()
                moveTo(831f, 628f)
                lineTo(790f, 586f)
                quadTo(824f, 552f, 842f, 509f)
                quadTo(860f, 466f, 860f, 420f)
                quadTo(860f, 370f, 839.5f, 327f)
                quadTo(819f, 284f, 783f, 257f)
                lineTo(829f, 211f)
                quadTo(872.97f, 252.17f, 896.48f, 306.09f)
                quadTo(920f, 360f, 920f, 420f)
                quadTo(920f, 480f, 897f, 533.55f)
                quadTo(874f, 587.11f, 831f, 628f)
                close()
            }
        }.build()
        return _ComputerSound!!
    }

@Suppress("ObjectPropertyName")
private var _ComputerSound: ImageVector? = null
