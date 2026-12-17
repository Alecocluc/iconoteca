package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pentagon20: ImageVector
    get() {
        if (_Pentagon20 != null) {
            return _Pentagon20!!
        }
        _Pentagon20 = ImageVector.Builder(
            name = "Pentagon20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.76f, 1.66f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.37f, -0.01f)
                lineTo(2.82f, 6.7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.67f, 2.7f)
                lineToRelative(2.15f, 5.95f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.65f, 17f)
                horizontalLineToRelative(6.83f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.36f, -1.7f)
                lineToRelative(2.03f, -6.02f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.68f, -2.64f)
                lineToRelative(-5.43f, -4.98f)
                close()
            }
        }.build()
        return _Pentagon20!!
    }

@Suppress("ObjectPropertyName")
private var _Pentagon20: ImageVector? = null
