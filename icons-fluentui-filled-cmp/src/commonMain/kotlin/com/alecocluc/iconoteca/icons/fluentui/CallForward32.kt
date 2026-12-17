package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallForward32: ImageVector
    get() {
        if (_CallForward32 != null) {
            return _CallForward32!!
        }
        _CallForward32 = ImageVector.Builder(
            name = "CallForward32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.89f, 4.16f)
                curveToRelative(2.08f, -2.08f, 4.73f, -2.31f, 6.71f, -2.1f)
                curveToRelative(2.64f, 0.3f, 3.77f, 2.95f, 3.3f, 5.16f)
                lineToRelative(-0.41f, 1.93f)
                arcToRelative(4f, 4f, 0f, false, true, -3.13f, 3.08f)
                lineToRelative(-2.68f, 0.54f)
                arcTo(7.31f, 7.31f, 0f, false, false, 11f, 16f)
                curveToRelative(0f, 1.37f, 0.25f, 2.28f, 0.47f, 2.8f)
                lineToRelative(0.2f, 0.43f)
                lineToRelative(2.69f, 0.54f)
                arcToRelative(4f, 4f, 0f, false, true, 3.13f, 3.08f)
                lineToRelative(0.4f, 1.93f)
                curveToRelative(0.48f, 2.21f, -0.65f, 4.86f, -3.29f, 5.15f)
                curveToRelative(-1.98f, 0.22f, -4.63f, 0f, -6.71f, -2.09f)
                arcToRelative(12.9f, 12.9f, 0f, false, true, -2.8f, -5.02f)
                arcToRelative(22.24f, 22.24f, 0f, false, true, 0f, -13.64f)
                arcToRelative(12.9f, 12.9f, 0f, false, true, 2.8f, -5.02f)
                close()
                moveTo(23.25f, 9.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.4f)
                lineTo(25.6f, 15f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(9.6f)
                lineToRelative(-3.77f, 3.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(5.46f, -5.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-5.46f, -5.5f)
                close()
            }
        }.build()
        return _CallForward32!!
    }

@Suppress("ObjectPropertyName")
private var _CallForward32: ImageVector? = null
