package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.RadioButton: ImageVector
    get() {
        if (_RadioButton != null) {
            return _RadioButton!!
        }
        _RadioButton = ImageVector.Builder(
            name = "RadioButton",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveToRelative(0f, -152f)
                arcToRelative(60f, 60f, 0f, true, false, 60f, 60f)
                arcTo(60.07f, 60.07f, 0f, false, false, 128f, 68f)
                close()
                moveToRelative(0f, 112f)
                arcToRelative(52f, 52f, 0f, true, true, 52f, -52f)
                arcTo(52.06f, 52.06f, 0f, false, true, 128f, 180f)
                close()
            }
        }.build()
        return _RadioButton!!
    }

@Suppress("ObjectPropertyName")
private var _RadioButton: ImageVector? = null
