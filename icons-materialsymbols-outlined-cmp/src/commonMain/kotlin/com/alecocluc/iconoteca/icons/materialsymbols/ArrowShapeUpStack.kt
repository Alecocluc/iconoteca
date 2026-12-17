package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ArrowShapeUpStack: ImageVector
    get() {
        if (_ArrowShapeUpStack != null) {
            return _ArrowShapeUpStack!!
        }
        _ArrowShapeUpStack = ImageVector.Builder(
            name = "ArrowShapeUpStack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(363f, 800f)
                lineTo(363f, 676f)
                lineTo(161f, 676f)
                lineTo(481f, 333f)
                lineTo(801f, 676f)
                lineTo(598f, 676f)
                lineTo(598f, 800f)
                lineTo(363f, 800f)
                close()
                moveTo(423f, 740f)
                lineTo(538f, 740f)
                lineTo(538f, 616f)
                lineTo(662f, 616f)
                lineTo(481f, 422f)
                lineTo(300f, 616f)
                lineTo(423f, 616f)
                lineTo(423f, 740f)
                close()
                moveTo(160f, 470f)
                lineTo(481f, 126f)
                lineTo(802f, 470f)
                lineTo(718f, 470f)
                lineTo(481f, 216f)
                lineTo(244f, 470f)
                lineTo(160f, 470f)
                close()
                moveTo(481f, 616f)
                close()
            }
        }.build()
        return _ArrowShapeUpStack!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShapeUpStack: ImageVector? = null
