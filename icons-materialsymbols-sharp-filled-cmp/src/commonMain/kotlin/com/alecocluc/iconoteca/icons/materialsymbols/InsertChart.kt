package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.InsertChart: ImageVector
    get() {
        if (_InsertChart != null) {
            return _InsertChart!!
        }
        _InsertChart = ImageVector.Builder(
            name = "InsertChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(284f, 683f)
                lineTo(344f, 683f)
                lineTo(344f, 408f)
                lineTo(284f, 408f)
                lineTo(284f, 683f)
                close()
                moveTo(450f, 683f)
                lineTo(510f, 683f)
                lineTo(510f, 277f)
                lineTo(450f, 277f)
                lineTo(450f, 683f)
                close()
                moveTo(616f, 683f)
                lineTo(676f, 683f)
                lineTo(676f, 535f)
                lineTo(616f, 535f)
                lineTo(616f, 683f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _InsertChart!!
    }

@Suppress("ObjectPropertyName")
private var _InsertChart: ImageVector? = null
