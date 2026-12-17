package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeleteLines20: ImageVector
    get() {
        if (_DeleteLines20 != null) {
            return _DeleteLines20!!
        }
        _DeleteLines20 = ImageVector.Builder(
            name = "DeleteLines20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-4f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1.05f)
                lineToRelative(-0.81f, 7f)
                horizontalLineToRelative(-1f)
                lineToRelative(0.8f, -7f)
                horizontalLineTo(4.56f)
                lineToRelative(1.18f, 10.23f)
                arcTo(2f, 2f, 0f, false, false, 7.73f, 17f)
                horizontalLineToRelative(2.36f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(7.73f)
                arcToRelative(3f, 3f, 0f, false, true, -2.98f, -2.66f)
                lineTo(3.55f, 5f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(4f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _DeleteLines20!!
    }

@Suppress("ObjectPropertyName")
private var _DeleteLines20: ImageVector? = null
