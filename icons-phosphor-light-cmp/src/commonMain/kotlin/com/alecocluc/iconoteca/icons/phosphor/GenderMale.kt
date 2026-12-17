package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GenderMale: ImageVector
    get() {
        if (_GenderMale != null) {
            return _GenderMale!!
        }
        _GenderMale = ImageVector.Builder(
            name = "GenderMale",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 34f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(33.52f)
                lineTo(154.72f, 92.79f)
                arcToRelative(78f, 78f, 0f, true, false, 4.42f, 114.4f)
                horizontalLineToRelative(0f)
                arcToRelative(78.11f, 78.11f, 0f, false, false, 4.07f, -105.91f)
                lineTo(210f, 54.49f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(40f)
                arcTo(6f, 6f, 0f, false, false, 216f, 34f)
                close()
                moveTo(150.66f, 198.7f)
                arcToRelative(66f, 66f, 0f, true, true, 0f, -93.36f)
                arcTo(66.1f, 66.1f, 0f, false, true, 150.66f, 198.7f)
                close()
            }
        }.build()
        return _GenderMale!!
    }

@Suppress("ObjectPropertyName")
private var _GenderMale: ImageVector? = null
