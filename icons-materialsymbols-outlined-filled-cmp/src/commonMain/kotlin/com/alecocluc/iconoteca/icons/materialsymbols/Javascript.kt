package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Javascript: ImageVector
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
                moveTo(274f, 600f)
                quadTo(259f, 600f, 249.5f, 590.5f)
                quadTo(240f, 581f, 240f, 566f)
                lineTo(240f, 500f)
                lineTo(288f, 500f)
                lineTo(288f, 552f)
                lineTo(372f, 552f)
                lineTo(372f, 360f)
                lineTo(420f, 360f)
                lineTo(420f, 566f)
                quadTo(420f, 581f, 410.5f, 590.5f)
                quadTo(401f, 600f, 386f, 600f)
                lineTo(274f, 600f)
                close()
                moveTo(514f, 600f)
                quadTo(499f, 600f, 489.5f, 590.5f)
                quadTo(480f, 581f, 480f, 566f)
                lineTo(480f, 520f)
                lineTo(528f, 520f)
                lineTo(528f, 552f)
                lineTo(632f, 552f)
                lineTo(632f, 499f)
                lineTo(514f, 499f)
                quadTo(500f, 499f, 490f, 489f)
                quadTo(480f, 479f, 480f, 465f)
                lineTo(480f, 394f)
                quadTo(480f, 379f, 489.5f, 369.5f)
                quadTo(499f, 360f, 514f, 360f)
                lineTo(646f, 360f)
                quadTo(661f, 360f, 670.5f, 369.5f)
                quadTo(680f, 379f, 680f, 394f)
                lineTo(680f, 440f)
                lineTo(632f, 440f)
                lineTo(632f, 408f)
                lineTo(528f, 408f)
                lineTo(528f, 461f)
                lineTo(646f, 461f)
                quadTo(660f, 461f, 670f, 471f)
                quadTo(680f, 481f, 680f, 495f)
                lineTo(680f, 566f)
                quadTo(680f, 581f, 670.5f, 590.5f)
                quadTo(661f, 600f, 646f, 600f)
                lineTo(514f, 600f)
                close()
            }
        }.build()
        return _Javascript!!
    }

@Suppress("ObjectPropertyName")
private var _Javascript: ImageVector? = null
