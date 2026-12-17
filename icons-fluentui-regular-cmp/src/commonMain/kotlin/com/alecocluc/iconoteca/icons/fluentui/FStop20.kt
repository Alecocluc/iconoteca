package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FStop20: ImageVector
    get() {
        if (_FStop20 != null) {
            return _FStop20!!
        }
        _FStop20 = ImageVector.Builder(
            name = "FStop20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.88f, 5.35f)
                arcToRelative(2.83f, 2.83f, 0f, false, true, 3.68f, -2.22f)
                lineToRelative(0.78f, 0.26f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.32f, -0.95f)
                lineToRelative(-0.8f, -0.26f)
                arcToRelative(3.83f, 3.83f, 0f, false, false, -4.96f, 3f)
                lineTo(9.24f, 9f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(3.57f)
                lineToRelative(-0.62f, 3.63f)
                arcToRelative(2.83f, 2.83f, 0f, false, true, -4.24f, 1.96f)
                lineToRelative(-0.45f, -0.27f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.52f, 0.86f)
                lineToRelative(0.46f, 0.27f)
                arcToRelative(3.83f, 3.83f, 0f, false, false, 5.74f, -2.65f)
                lineToRelative(0.65f, -3.8f)
                horizontalLineToRelative(3.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3.24f)
                lineToRelative(0.62f, -3.65f)
                close()
            }
        }.build()
        return _FStop20!!
    }

@Suppress("ObjectPropertyName")
private var _FStop20: ImageVector? = null
