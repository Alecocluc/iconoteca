package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.EditRoad: ImageVector
    get() {
        if (_EditRoad != null) {
            return _EditRoad!!
        }
        _EditRoad = ImageVector.Builder(
            name = "EditRoad",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(660f, 492f)
                lineTo(660f, 160f)
                lineTo(720f, 160f)
                lineTo(720f, 432f)
                lineTo(660f, 492f)
                close()
                moveTo(160f, 800f)
                lineTo(160f, 160f)
                lineTo(220f, 160f)
                lineTo(220f, 800f)
                lineTo(160f, 800f)
                close()
                moveTo(410f, 316f)
                lineTo(410f, 160f)
                lineTo(470f, 160f)
                lineTo(470f, 316f)
                lineTo(410f, 316f)
                close()
                moveTo(410f, 558f)
                lineTo(410f, 402f)
                lineTo(470f, 402f)
                lineTo(470f, 558f)
                lineTo(410f, 558f)
                close()
                moveTo(410f, 800f)
                lineTo(410f, 644f)
                lineTo(470f, 644f)
                lineTo(470f, 800f)
                lineTo(410f, 800f)
                close()
                moveTo(560f, 800f)
                lineTo(560f, 677f)
                lineTo(823f, 415f)
                lineTo(945f, 537f)
                lineTo(683f, 800f)
                lineTo(560f, 800f)
                close()
                moveTo(860f, 537f)
                lineTo(823f, 500f)
                lineTo(860f, 537f)
                close()
                moveTo(620f, 740f)
                lineTo(658f, 740f)
                lineTo(779f, 618f)
                lineTo(761f, 599f)
                lineTo(742f, 581f)
                lineTo(620f, 702f)
                lineTo(620f, 740f)
                close()
                moveTo(761f, 599f)
                lineTo(742f, 581f)
                lineTo(779f, 618f)
                lineTo(761f, 599f)
                close()
            }
        }.build()
        return _EditRoad!!
    }

@Suppress("ObjectPropertyName")
private var _EditRoad: ImageVector? = null
