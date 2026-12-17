package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Javascript: ImageVector
    get() {
        if (_Javascript != null) {
            return _Javascript!!
        }
        _Javascript = ImageVector.Builder(
            name = "Javascript",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 600f)
                lineTo(240f, 500f)
                lineTo(288f, 500f)
                lineTo(288f, 552f)
                lineTo(372f, 552f)
                lineTo(372f, 360f)
                lineTo(420f, 360f)
                lineTo(420f, 600f)
                lineTo(240f, 600f)
                close()
                moveTo(480f, 600f)
                lineTo(480f, 520f)
                lineTo(528f, 520f)
                lineTo(528f, 552f)
                lineTo(632f, 552f)
                lineTo(632f, 499f)
                lineTo(480f, 499f)
                lineTo(480f, 360f)
                lineTo(680f, 360f)
                lineTo(680f, 440f)
                lineTo(632f, 440f)
                lineTo(632f, 408f)
                lineTo(528f, 408f)
                lineTo(528f, 461f)
                lineTo(680f, 461f)
                lineTo(680f, 600f)
                lineTo(480f, 600f)
                close()
            }
        }.build()
        return _Javascript!!
    }

@Suppress("ObjectPropertyName")
private var _Javascript: ImageVector? = null
