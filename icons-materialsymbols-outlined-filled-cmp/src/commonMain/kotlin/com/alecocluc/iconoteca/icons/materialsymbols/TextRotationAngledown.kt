package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TextRotationAngledown: ImageVector
    get() {
        if (_TextRotationAngledown != null) {
            return _TextRotationAngledown!!
        }
        _TextRotationAngledown = ImageVector.Builder(
            name = "TextRotationAngledown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(420f, 840f)
                lineTo(420f, 780f)
                lineTo(498f, 780f)
                lineTo(92f, 374f)
                lineTo(134f, 332f)
                lineTo(540f, 738f)
                lineTo(540f, 660f)
                lineTo(600f, 660f)
                lineTo(600f, 840f)
                lineTo(420f, 840f)
                close()
                moveTo(605f, 603f)
                lineTo(566f, 563f)
                lineTo(620f, 449f)
                lineTo(486f, 313f)
                lineTo(371f, 367f)
                lineTo(331f, 328f)
                lineTo(760f, 134f)
                lineTo(800f, 174f)
                lineTo(605f, 603f)
                close()
                moveTo(530f, 291f)
                lineTo(642f, 405f)
                lineTo(741f, 195f)
                lineTo(739f, 192f)
                lineTo(530f, 291f)
                close()
            }
        }.build()
        return _TextRotationAngledown!!
    }

@Suppress("ObjectPropertyName")
private var _TextRotationAngledown: ImageVector? = null
