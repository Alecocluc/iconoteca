package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Crop32: ImageVector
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
                moveTo(9f, 3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineTo(6.5f)
                horizontalLineTo(3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(11.5f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, 5f)
                horizontalLineTo(23f)
                verticalLineToRelative(3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(25.5f)
                horizontalLineToRelative(3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(11.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9f, 20.5f)
                verticalLineTo(3.25f)
                close()
                moveToRelative(14f, 8.25f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(-10f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                horizontalLineToRelative(-10f)
                verticalLineTo(9f)
                horizontalLineToRelative(10f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                close()
            }
        }.build()
        return _Crop32!!
    }

@Suppress("ObjectPropertyName")
private var _Crop32: ImageVector? = null
