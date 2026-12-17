package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Edit20: ImageVector
    get() {
        if (_Edit20 != null) {
            return _Edit20!!
        }
        _Edit20 = ImageVector.Builder(
            name = "Edit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.92f, 2.87f)
                arcToRelative(2.97f, 2.97f, 0f, false, true, 4.2f, 4.21f)
                lineToRelative(-0.66f, 0.67f)
                lineToRelative(-4.2f, -4.2f)
                lineToRelative(0.66f, -0.68f)
                close()
                moveToRelative(-1.38f, 1.38f)
                lineToRelative(-8f, 8f)
                curveToRelative(-0.32f, 0.33f, -0.55f, 0.74f, -0.65f, 1.2f)
                lineToRelative(-0.88f, 3.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.6f)
                lineToRelative(3.92f, -0.87f)
                curveToRelative(0.47f, -0.1f, 0.9f, -0.34f, 1.24f, -0.68f)
                lineToRelative(7.98f, -7.98f)
                lineToRelative(-4.2f, -4.21f)
                close()
            }
        }.build()
        return _Edit20!!
    }

@Suppress("ObjectPropertyName")
private var _Edit20: ImageVector? = null
