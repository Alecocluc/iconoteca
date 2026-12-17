package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DeveloperBoard: ImageVector
    get() {
        if (_DeveloperBoard != null) {
            return _DeveloperBoard!!
        }
        _DeveloperBoard = ImageVector.Builder(
            name = "DeveloperBoard",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(90f, 840f)
                lineTo(90f, 120f)
                lineTo(810f, 120f)
                lineTo(810f, 240f)
                lineTo(870f, 240f)
                lineTo(870f, 300f)
                lineTo(810f, 300f)
                lineTo(810f, 450f)
                lineTo(870f, 450f)
                lineTo(870f, 510f)
                lineTo(810f, 510f)
                lineTo(810f, 660f)
                lineTo(870f, 660f)
                lineTo(870f, 720f)
                lineTo(810f, 720f)
                lineTo(810f, 840f)
                lineTo(90f, 840f)
                close()
                moveTo(150f, 780f)
                lineTo(750f, 780f)
                lineTo(750f, 180f)
                lineTo(150f, 180f)
                lineTo(150f, 780f)
                close()
                moveTo(210f, 720f)
                lineTo(463f, 720f)
                lineTo(463f, 520f)
                lineTo(210f, 520f)
                lineTo(210f, 720f)
                close()
                moveTo(493f, 384f)
                lineTo(690f, 384f)
                lineTo(690f, 240f)
                lineTo(493f, 240f)
                lineTo(493f, 384f)
                close()
                moveTo(210f, 490f)
                lineTo(463f, 490f)
                lineTo(463f, 240f)
                lineTo(210f, 240f)
                lineTo(210f, 490f)
                close()
                moveTo(493f, 720f)
                lineTo(690f, 720f)
                lineTo(690f, 414f)
                lineTo(493f, 414f)
                lineTo(493f, 720f)
                close()
                moveTo(150f, 780f)
                lineTo(150f, 180f)
                lineTo(150f, 780f)
                close()
            }
        }.build()
        return _DeveloperBoard!!
    }

@Suppress("ObjectPropertyName")
private var _DeveloperBoard: ImageVector? = null
