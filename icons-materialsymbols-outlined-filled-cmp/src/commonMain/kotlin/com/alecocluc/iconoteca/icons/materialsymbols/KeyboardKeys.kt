package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.KeyboardKeys: ImageVector
    get() {
        if (_KeyboardKeys != null) {
            return _KeyboardKeys!!
        }
        _KeyboardKeys = ImageVector.Builder(
            name = "KeyboardKeys",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(287f, 675f)
                lineTo(287f, 615f)
                lineTo(674f, 615f)
                lineTo(674f, 675f)
                lineTo(287f, 675f)
                close()
                moveTo(123f, 510f)
                lineTo(123f, 450f)
                lineTo(183f, 450f)
                lineTo(183f, 510f)
                lineTo(123f, 510f)
                close()
                moveTo(287f, 510f)
                lineTo(287f, 450f)
                lineTo(347f, 450f)
                lineTo(347f, 510f)
                lineTo(287f, 510f)
                close()
                moveTo(450f, 510f)
                lineTo(450f, 450f)
                lineTo(510f, 450f)
                lineTo(510f, 510f)
                lineTo(450f, 510f)
                close()
                moveTo(614f, 510f)
                lineTo(614f, 450f)
                lineTo(674f, 450f)
                lineTo(674f, 510f)
                lineTo(614f, 510f)
                close()
                moveTo(777f, 510f)
                lineTo(777f, 450f)
                lineTo(837f, 450f)
                lineTo(837f, 510f)
                lineTo(777f, 510f)
                close()
                moveTo(123f, 345f)
                lineTo(123f, 285f)
                lineTo(183f, 285f)
                lineTo(183f, 345f)
                lineTo(123f, 345f)
                close()
                moveTo(287f, 345f)
                lineTo(287f, 285f)
                lineTo(347f, 285f)
                lineTo(347f, 345f)
                lineTo(287f, 345f)
                close()
                moveTo(450f, 345f)
                lineTo(450f, 285f)
                lineTo(510f, 285f)
                lineTo(510f, 345f)
                lineTo(450f, 345f)
                close()
                moveTo(614f, 345f)
                lineTo(614f, 285f)
                lineTo(674f, 285f)
                lineTo(674f, 345f)
                lineTo(614f, 345f)
                close()
                moveTo(777f, 345f)
                lineTo(777f, 285f)
                lineTo(837f, 285f)
                lineTo(837f, 345f)
                lineTo(777f, 345f)
                close()
            }
        }.build()
        return _KeyboardKeys!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardKeys: ImageVector? = null
