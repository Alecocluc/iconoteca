package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PinOff28: ImageVector
    get() {
        if (_PinOff28 != null) {
            return _PinOff28!!
        }
        _PinOff28 = ImageVector.Builder(
            name = "PinOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(7.57f, 7.57f)
                lineToRelative(-3.62f, 1.4f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.61f, 2.87f)
                lineToRelative(3.13f, 3.13f)
                lineTo(3f, 23.94f)
                verticalLineTo(25f)
                horizontalLineToRelative(1.06f)
                lineToRelative(5.69f, -5.69f)
                lineToRelative(3.13f, 3.13f)
                curveToRelative(0.9f, 0.9f, 2.42f, 0.57f, 2.87f, -0.6f)
                lineToRelative(1.4f, -3.63f)
                lineToRelative(7.57f, 7.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(12.7f, 14.83f)
                arcToRelative(3.4f, 3.4f, 0f, false, false, -0.04f, 0.11f)
                lineToRelative(-1.59f, 4.13f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.4f, 0.1f)
                lineToRelative(-7.33f, -7.33f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, 0.09f, -0.41f)
                lineToRelative(4.13f, -1.6f)
                curveToRelative(0.03f, 0f, 0.07f, -0.02f, 0.11f, -0.04f)
                lineTo(16f, 17.05f)
                close()
                moveTo(11.8f, 8.62f)
                lineToRelative(1.13f, 1.12f)
                lineToRelative(2.23f, -4.71f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 2.82f, -0.5f)
                lineToRelative(5.48f, 5.5f)
                curveToRelative(0.86f, 0.85f, 0.6f, 2.3f, -0.49f, 2.81f)
                lineToRelative(-4.71f, 2.23f)
                lineToRelative(1.12f, 1.13f)
                lineToRelative(4.23f, -2f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0.91f, -5.24f)
                lineToRelative(-5.48f, -5.48f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -5.24f, 0.9f)
                lineToRelative(-2f, 4.24f)
                close()
            }
        }.build()
        return _PinOff28!!
    }

@Suppress("ObjectPropertyName")
private var _PinOff28: ImageVector? = null
