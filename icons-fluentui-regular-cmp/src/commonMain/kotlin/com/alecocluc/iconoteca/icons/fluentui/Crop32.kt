package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Crop32: ImageVector
    get() {
        if (_Crop32 != null) {
            return _Crop32!!
        }
        _Crop32 = ImageVector.Builder(
            name = "Crop32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(11.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, 4.5f)
                horizontalLineTo(23f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(11.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9f, 20.5f)
                verticalLineTo(3f)
                close()
                moveToRelative(14f, 8.5f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-10f)
                arcTo(4.5f, 4.5f, 0f, false, false, 20.5f, 7f)
                horizontalLineToRelative(-10f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(10f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                close()
            }
        }.build()
        return _Crop32!!
    }

@Suppress("ObjectPropertyName")
private var _Crop32: ImageVector? = null
