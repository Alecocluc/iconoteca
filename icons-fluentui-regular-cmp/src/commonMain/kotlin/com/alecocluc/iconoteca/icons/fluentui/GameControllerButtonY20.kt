package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GameControllerButtonY20: ImageVector
    get() {
        if (_GameControllerButtonY20 != null) {
            return _GameControllerButtonY20!!
        }
        _GameControllerButtonY20 = ImageVector.Builder(
            name = "GameControllerButtonY20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
                moveToRelative(2.08f, 3.24f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.84f, 0.52f)
                lineToRelative(-2.42f, 3.88f)
                verticalLineToRelative(2.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2.86f)
                lineTo(7.08f, 6.76f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.84f, -0.52f)
                lineTo(10f, 9.56f)
                lineToRelative(2.08f, -3.32f)
                close()
            }
        }.build()
        return _GameControllerButtonY20!!
    }

@Suppress("ObjectPropertyName")
private var _GameControllerButtonY20: ImageVector? = null
