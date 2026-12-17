package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LiveOff16: ImageVector
    get() {
        if (_LiveOff16 != null) {
            return _LiveOff16!!
        }
        _LiveOff16 = ImageVector.Builder(
            name = "LiveOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.32f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8.1f, 9f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-0.1f)
                lineTo(5.13f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0.4f, 4.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.71f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.41f, -5.9f)
                lineTo(3.34f, 4.23f)
                arcToRelative(6f, 6f, 0f, false, false, 0.42f, 8.02f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, -0.42f, -9.43f)
                lineTo(1.15f, 2.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(11.1f, 1.73f)
                curveToRelative(0.19f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, 0.88f, 8.83f)
                lineToRelative(-0.73f, -0.73f)
                arcToRelative(6f, 6f, 0f, false, false, -0.86f, -7.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(-1.78f, 1.77f)
                curveToRelative(0.2f, -0.2f, 0.52f, -0.2f, 0.71f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0.82f, 5.23f)
                lineToRelative(-0.75f, -0.75f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -0.78f, -3.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _LiveOff16!!
    }

@Suppress("ObjectPropertyName")
private var _LiveOff16: ImageVector? = null
