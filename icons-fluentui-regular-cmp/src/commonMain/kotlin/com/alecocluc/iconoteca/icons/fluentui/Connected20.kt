package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Connected20: ImageVector
    get() {
        if (_Connected20 != null) {
            return _Connected20!!
        }
        _Connected20 = ImageVector.Builder(
            name = "Connected20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.88f, 6.59f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(8.63f, 7.9f)
                arcToRelative(2.49f, 2.49f, 0f, false, true, 2.76f, 0f)
                lineToRelative(2.03f, -2.03f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(12.1f, 8.63f)
                arcToRelative(2.49f, 2.49f, 0f, false, true, 0f, 2.76f)
                lineToRelative(2.03f, 2.03f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-2.04f, -2.02f)
                arcToRelative(2.49f, 2.49f, 0f, false, true, -2.76f, 0f)
                lineTo(6.6f, 14.12f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(2.02f, -2.04f)
                arcToRelative(2.49f, 2.49f, 0f, false, true, 0f, -2.76f)
                lineTo(5.88f, 6.6f)
                close()
                moveTo(6f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                close()
                moveToRelative(11f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                close()
                moveTo(4.5f, 17f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveTo(17f, 15.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                close()
                moveTo(11.5f, 10f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                close()
            }
        }.build()
        return _Connected20!!
    }

@Suppress("ObjectPropertyName")
private var _Connected20: ImageVector? = null
