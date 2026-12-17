package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Agents32: ImageVector
    get() {
        if (_Agents32 != null) {
            return _Agents32!!
        }
        _Agents32 = ImageVector.Builder(
            name = "Agents32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.68f, 3f)
                arcToRelative(5.14f, 5.14f, 0f, false, false, -0.9f, 1.83f)
                lineToRelative(-5.5f, 20.66f)
                arcToRelative(1f, 1f, 0f, true, false, 1.94f, 0.52f)
                lineToRelative(5.5f, -20.67f)
                arcTo(3.15f, 3.15f, 0f, false, true, 20.7f, 3f)
                arcToRelative(4f, 4f, 0f, false, true, 3.4f, 2f)
                lineToRelative(5.5f, 9.5f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 3f)
                lineToRelative(-5.78f, 10f)
                arcToRelative(3f, 3f, 0f, false, true, -2.6f, 1.5f)
                horizontalLineToRelative(-5.91f)
                curveToRelative(0.4f, -0.53f, 0.72f, -1.15f, 0.9f, -1.83f)
                lineToRelative(5.5f, -20.67f)
                arcTo(1f, 1f, 0f, false, false, 19.78f, 6f)
                lineToRelative(-5.5f, 20.67f)
                arcTo(3.15f, 3.15f, 0f, false, true, 11.3f, 29f)
                arcToRelative(4f, 4f, 0f, false, true, -3.41f, -2f)
                lineTo(2.4f, 17.5f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -3f)
                lineToRelative(5.78f, -10f)
                arcToRelative(3f, 3f, 0f, false, true, 2.6f, -1.5f)
                horizontalLineToRelative(5.9f)
                close()
            }
        }.build()
        return _Agents32!!
    }

@Suppress("ObjectPropertyName")
private var _Agents32: ImageVector? = null
