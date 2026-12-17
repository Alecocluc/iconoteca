package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSort20: ImageVector
    get() {
        if (_ArrowSort20 != null) {
            return _ArrowSort20!!
        }
        _ArrowSort20 = ImageVector.Builder(
            name = "ArrowSort20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.35f, 7.35f)
                lineTo(5f, 4.71f)
                verticalLineTo(16.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(4.7f)
                lineToRelative(2.65f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-3.49f, -3.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 5.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.39f, 0.18f)
                lineTo(1.65f, 6.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                close()
                moveToRelative(15.3f, 5.3f)
                lineTo(15f, 15.29f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(11.8f)
                lineToRelative(-2.65f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(3.49f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.36f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.39f, -0.18f)
                lineToRelative(3.46f, -3.47f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                close()
            }
        }.build()
        return _ArrowSort20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSort20: ImageVector? = null
