package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDown20: ImageVector
    get() {
        if (_ArrowDown20 != null) {
            return _ArrowDown20!!
        }
        _ArrowDown20 = ImageVector.Builder(
            name = "ArrowDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.8f, 11.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.1f, -1.04f)
                lineToRelative(-4.95f, 5.24f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(12.73f)
                lineToRelative(-4.96f, -5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.09f, 1.04f)
                lineToRelative(6.07f, 6.41f)
                arcToRelative(1f, 1f, 0f, false, false, 1.45f, 0f)
                lineToRelative(6.07f, -6.41f)
                close()
            }
        }.build()
        return _ArrowDown20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDown20: ImageVector? = null
