package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDown48: ImageVector
    get() {
        if (_ArrowDown48 != null) {
            return _ArrowDown48!!
        }
        _ArrowDown48 = ImageVector.Builder(
            name = "ArrowDown48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.5f, 5.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineToRelative(31.84f)
                lineToRelative(-12.18f, -12.4f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.14f, 2.11f)
                lineToRelative(14.75f, 15f)
                arcToRelative(1.48f, 1.48f, 0f, false, false, 1.07f, 0.45f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.07f, -0.45f)
                lineToRelative(14.75f, -15f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.14f, -2.1f)
                lineTo(25.5f, 37.09f)
                verticalLineTo(5.25f)
                close()
            }
        }.build()
        return _ArrowDown48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDown48: ImageVector? = null
