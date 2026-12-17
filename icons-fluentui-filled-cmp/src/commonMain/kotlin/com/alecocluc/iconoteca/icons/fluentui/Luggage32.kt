package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Luggage32: ImageVector
    get() {
        if (_Luggage32 != null) {
            return _Luggage32!!
        }
        _Luggage32 = ImageVector.Builder(
            name = "Luggage32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-0.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                arcTo(4.5f, 4.5f, 0f, false, true, 27f, 9.5f)
                verticalLineToRelative(15f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4f, 4.47f)
                verticalLineTo(30f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineTo(11f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-1.03f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4f, -4.47f)
                verticalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 9.5f, 5f)
                horizontalLineTo(12f)
                verticalLineTo(3f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(4f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4.5f)
                verticalLineTo(3f)
                horizontalLineTo(14f)
                close()
                moveToRelative(-3f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(11f)
                close()
            }
        }.build()
        return _Luggage32!!
    }

@Suppress("ObjectPropertyName")
private var _Luggage32: ImageVector? = null
