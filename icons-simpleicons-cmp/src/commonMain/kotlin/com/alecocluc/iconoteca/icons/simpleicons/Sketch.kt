package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Sketch: ImageVector
    get() {
        if (_Sketch != null) {
            return _Sketch!!
        }
        _Sketch = ImageVector.Builder(
            name = "Sketch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 1.25f)
                lineToRelative(6.75f, 6.637f)
                verticalLineTo(2f)
                lineTo(12f, 1.25f)
                close()
                moveToRelative(0f, 0f)
                lineToRelative(-6.05f, 7f)
                horizontalLineToRelative(12.1f)
                lineToRelative(-6.05f, -7f)
                close()
                moveToRelative(0f, 0f)
                lineTo(5.25f, 2f)
                verticalLineToRelative(5.887f)
                lineTo(12f, 1.25f)
                close()
                moveTo(5.25f, 2f)
                lineTo(0f, 9f)
                lineToRelative(4.416f, -0.68f)
                lineTo(5.25f, 2f)
                close()
                moveTo(0f, 9f)
                lineToRelative(11.959f, 13.703f)
                lineToRelative(0.008f, -0.014f)
                lineTo(4.443f, 9f)
                horizontalLineTo(0f)
                close()
                moveToRelative(18.75f, -7f)
                lineToRelative(0.834f, 6.32f)
                lineTo(24f, 9f)
                lineToRelative(-5.25f, -7f)
                close()
                moveTo(24f, 9f)
                horizontalLineToRelative(-4.506f)
                lineToRelative(-7.523f, 13.69f)
                lineToRelative(0.029f, 0.06f)
                lineTo(24f, 9f)
                close()
                moveTo(12f, 22.75f)
                lineToRelative(-0.031f, -0.057f)
                lineToRelative(-0.008f, 0.012f)
                lineToRelative(0.039f, 0.045f)
                close()
                moveTo(5.436f, 9f)
                lineToRelative(6.533f, 13.686f)
                lineTo(18.564f, 9f)
                horizontalLineTo(5.436f)
                close()
            }
        }.build()
        return _Sketch!!
    }

@Suppress("ObjectPropertyName")
private var _Sketch: ImageVector? = null
