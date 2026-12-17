package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataArea32: ImageVector
    get() {
        if (_DataArea32 != null) {
            return _DataArea32!!
        }
        _DataArea32 = ImageVector.Builder(
            name = "DataArea32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(10.98f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 0.04f)
                verticalLineToRelative(9.48f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineTo(28f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1.6f, -0.8f)
                lineToRelative(-7.5f, 5.63f)
                lineToRelative(-5.45f, -2.72f)
                arcToRelative(1f, 1f, 0f, false, false, -0.84f, -0.03f)
                lineTo(5f, 13.48f)
                verticalLineTo(4f)
                close()
                moveToRelative(0f, 11.66f)
                lineToRelative(5.97f, -2.56f)
                lineToRelative(5.58f, 2.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.05f, -0.1f)
                lineTo(24f, 11f)
                verticalLineToRelative(16f)
                horizontalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 24.5f)
                verticalLineToRelative(-8.84f)
                close()
            }
        }.build()
        return _DataArea32!!
    }

@Suppress("ObjectPropertyName")
private var _DataArea32: ImageVector? = null
