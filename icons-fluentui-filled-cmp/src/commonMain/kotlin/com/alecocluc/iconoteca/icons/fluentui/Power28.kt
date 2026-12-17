package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Power28: ImageVector
    get() {
        if (_Power28 != null) {
            return _Power28!!
        }
        _Power28 = ImageVector.Builder(
            name = "Power28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(3f)
                close()
                moveToRelative(-4.6f, 3.75f)
                arcToRelative(1f, 1f, 0f, true, false, -0.8f, -1.83f)
                arcToRelative(11f, 11f, 0f, true, false, 8.8f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -0.8f, 1.83f)
                arcToRelative(9f, 9f, 0f, true, true, -7.2f, 0f)
                close()
            }
        }.build()
        return _Power28!!
    }

@Suppress("ObjectPropertyName")
private var _Power28: ImageVector? = null
