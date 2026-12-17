package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Alert32: ImageVector
    get() {
        if (_Alert32 != null) {
            return _Alert32!!
        }
        _Alert32 = ImageVector.Builder(
            name = "Alert32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, 9f)
                verticalLineToRelative(4.8f)
                lineToRelative(-1.93f, 4.83f)
                arcTo(1f, 1f, 0f, false, false, 6f, 24f)
                horizontalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 0.93f, -1.37f)
                lineTo(25f, 17.8f)
                verticalLineTo(13f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, -9f)
                close()
                moveToRelative(3f, 20f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                horizontalLineToRelative(6f)
                close()
                moveTo(8f, 13f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(4.8f)
                arcToRelative(1f, 1f, 0f, false, false, 0.07f, 0.38f)
                lineTo(26f, 23f)
                horizontalLineTo(6f)
                lineToRelative(1.93f, -4.82f)
                arcTo(1f, 1f, 0f, false, false, 8f, 17.8f)
                verticalLineTo(13f)
                close()
            }
        }.build()
        return _Alert32!!
    }

@Suppress("ObjectPropertyName")
private var _Alert32: ImageVector? = null
