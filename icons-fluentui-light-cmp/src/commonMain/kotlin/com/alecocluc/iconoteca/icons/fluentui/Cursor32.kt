package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Cursor32: ImageVector
    get() {
        if (_Cursor32 != null) {
            return _Cursor32!!
        }
        _Cursor32 = ImageVector.Builder(
            name = "Cursor32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.43f, -1.17f)
                lineToRelative(19f, 14.99f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.94f, 2.68f)
                horizontalLineTo(16.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.19f)
                lineToRelative(-7.22f, 9.23f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 28.5f)
                verticalLineToRelative(-25f)
                close()
                moveToRelative(1.8f, -0.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.8f, 0.4f)
                verticalLineTo(28.5f)
                curveToRelative(0f, 0.47f, 0.6f, 0.68f, 0.89f, 0.3f)
                lineToRelative(7.23f, -9.23f)
                arcTo(1.5f, 1.5f, 0f, false, true, 16.3f, 19f)
                horizontalLineToRelative(10.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.3f, -0.9f)
                lineTo(7.8f, 3.11f)
                close()
            }
        }.build()
        return _Cursor32!!
    }

@Suppress("ObjectPropertyName")
private var _Cursor32: ImageVector? = null
