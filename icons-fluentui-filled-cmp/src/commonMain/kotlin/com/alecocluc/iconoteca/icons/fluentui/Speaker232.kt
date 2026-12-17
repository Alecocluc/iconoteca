package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Speaker232: ImageVector
    get() {
        if (_Speaker232 != null) {
            return _Speaker232!!
        }
        _Speaker232 = ImageVector.Builder(
            name = "Speaker232",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 5.43f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.65f, -0.97f)
                lineTo(11.27f, 9.3f)
                arcToRelative(2f, 2f, 0f, false, true, -1.53f, 0.71f)
                horizontalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(3.74f)
                arcToRelative(2f, 2f, 0f, false, true, 1.53f, 0.7f)
                lineToRelative(4.08f, 4.84f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.65f, -0.97f)
                verticalLineTo(5.43f)
                close()
                moveToRelative(3.43f, 3.75f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0.25f)
                arcTo(11.53f, 11.53f, 0f, false, true, 25.05f, 16f)
                curveToRelative(0f, 2.24f, -0.77f, 4.44f, -2.24f, 6.57f)
                arcToRelative(1f, 1f, 0f, true, true, -1.64f, -1.14f)
                arcTo(9.54f, 9.54f, 0f, false, false, 23.06f, 16f)
                curveToRelative(0f, -1.76f, -0.6f, -3.56f, -1.88f, -5.43f)
                arcToRelative(1f, 1f, 0f, false, true, 0.25f, -1.4f)
                close()
                moveToRelative(4.26f, -3.9f)
                arcToRelative(1f, 1f, 0f, false, false, -1.38f, 1.44f)
                curveTo(26.7f, 9f, 27.94f, 12.46f, 27.94f, 16f)
                curveToRelative(0f, 3.54f, -1.24f, 7f, -3.63f, 9.28f)
                arcToRelative(1f, 1f, 0f, false, false, 1.38f, 1.44f)
                curveTo(28.55f, 24f, 29.94f, 19.96f, 29.94f, 16f)
                curveToRelative(0f, -3.96f, -1.39f, -8f, -4.25f, -10.72f)
                close()
            }
        }.build()
        return _Speaker232!!
    }

@Suppress("ObjectPropertyName")
private var _Speaker232: ImageVector? = null
