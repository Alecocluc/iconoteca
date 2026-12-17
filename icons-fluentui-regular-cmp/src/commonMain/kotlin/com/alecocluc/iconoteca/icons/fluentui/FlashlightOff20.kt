package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlashlightOff20: ImageVector
    get() {
        if (_FlashlightOff20 != null) {
            return _FlashlightOff20!!
        }
        _FlashlightOff20 = ImageVector.Builder(
            name = "FlashlightOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(7f, 7.71f)
                verticalLineToRelative(1.08f)
                lineToRelative(-4.3f, 4.3f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.82f)
                lineTo(4.1f, 17.3f)
                arcToRelative(2f, 2f, 0f, false, false, 2.82f, 0f)
                lineToRelative(4.3f, -4.29f)
                horizontalLineToRelative(1.08f)
                lineToRelative(4.86f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(12.67f, 9.13f)
                lineToRelative(-1.06f, 1.06f)
                lineToRelative(0.65f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.24f, -0.14f)
                lineToRelative(1.44f, -1.44f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -2.82f)
                lineTo(11.41f, 3.2f)
                arcToRelative(2f, 2f, 0f, false, false, -2.82f, 0f)
                lineTo(7.15f, 4.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.14f, 0.24f)
                lineToRelative(0.65f, 0.65f)
                lineTo(9.3f, 3.91f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                lineToRelative(5.38f, 5.38f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-0.57f, 0.57f)
                close()
                moveToRelative(-7.67f, 1.57f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(1f, -1f)
                close()
                moveTo(7.5f, 9.71f)
                lineToRelative(2.8f, 2.79f)
                lineToRelative(-4.1f, 4.09f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineTo(3.4f, 15.2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                lineTo(7.5f, 9.71f)
                close()
            }
        }.build()
        return _FlashlightOff20!!
    }

@Suppress("ObjectPropertyName")
private var _FlashlightOff20: ImageVector? = null
