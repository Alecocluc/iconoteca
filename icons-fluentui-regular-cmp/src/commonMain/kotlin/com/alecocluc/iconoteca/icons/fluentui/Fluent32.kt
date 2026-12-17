package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Fluent32: ImageVector
    get() {
        if (_Fluent32 != null) {
            return _Fluent32!!
        }
        _Fluent32 = ImageVector.Builder(
            name = "Fluent32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.55f, 2.1f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, 0f)
                lineToRelative(8f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.8f)
                lineTo(19.24f, 11f)
                lineToRelative(6.2f, 3.1f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.8f)
                lineTo(18f, 19.61f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, false, true, -1.49f, 0.87f)
                lineToRelative(-8f, -4.5f)
                arcTo(1f, 1f, 0f, false, true, 8f, 24.5f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 0.55f, -0.9f)
                lineToRelative(8f, -4f)
                close()
                moveTo(10f, 7.63f)
                verticalLineToRelative(16.3f)
                lineToRelative(6f, 3.37f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, true, 0.55f, -0.9f)
                lineToRelative(6.21f, -3.1f)
                lineToRelative(-6.2f, -3.1f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.8f)
                lineToRelative(6.2f, -3.1f)
                lineTo(17f, 4.12f)
                lineToRelative(-7f, 3.5f)
                close()
            }
        }.build()
        return _Fluent32!!
    }

@Suppress("ObjectPropertyName")
private var _Fluent32: ImageVector? = null
