package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRedo28: ImageVector
    get() {
        if (_ArrowRedo28 != null) {
            return _ArrowRedo28!!
        }
        _ArrowRedo28 = ImageVector.Builder(
            name = "ArrowRedo28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.01f, 5.44f)
                arcToRelative(5.76f, 5.76f, 0f, false, true, 7.83f, 0.11f)
                lineTo(20.55f, 11f)
                horizontalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6.62f)
                lineTo(16.23f, 4.1f)
                arcToRelative(7.76f, 7.76f, 0f, false, false, -10.8f, 11.15f)
                lineToRelative(10.63f, 10.46f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineTo(6.82f, 13.83f)
                arcToRelative(5.76f, 5.76f, 0f, false, true, 0.2f, -8.4f)
                close()
            }
        }.build()
        return _ArrowRedo28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRedo28: ImageVector? = null
