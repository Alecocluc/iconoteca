package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.DarkMode: ImageVector
    get() {
        if (_DarkMode != null) {
            return _DarkMode!!
        }
        _DarkMode = ImageVector.Builder(
            name = "DarkMode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.01f, 3.05f)
                curveTo(6.51f, 3.54f, 3f, 7.36f, 3f, 12f)
                arcToRelative(9f, 9f, 0f, false, false, 9f, 9f)
                curveToRelative(4.63f, 0f, 8.45f, -3.5f, 8.95f, -8f)
                curveToRelative(0.09f, -0.79f, -0.78f, -1.42f, -1.54f, -0.95f)
                arcTo(5.403f, 5.403f, 0f, false, true, 11.1f, 7.5f)
                curveToRelative(0f, -1.06f, 0.31f, -2.06f, 0.84f, -2.89f)
                curveToRelative(0.45f, -0.67f, -0.04f, -1.63f, -0.93f, -1.56f)
                close()
            }
        }.build()
        return _DarkMode!!
    }

@Suppress("ObjectPropertyName")
private var _DarkMode: ImageVector? = null
