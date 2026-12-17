package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Crop32: ImageVector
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
                moveTo(8f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(7f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(7f)
                verticalLineToRelative(12.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, 4.5f)
                horizontalLineTo(24f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(25f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-18f)
                arcTo(3.5f, 3.5f, 0f, false, true, 8f, 20.5f)
                verticalLineToRelative(-18f)
                close()
                moveTo(20.5f, 8f)
                horizontalLineToRelative(-11f)
                verticalLineTo(7f)
                horizontalLineToRelative(11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-11f)
                arcTo(3.5f, 3.5f, 0f, false, false, 20.5f, 8f)
                close()
            }
        }.build()
        return _Crop32!!
    }

@Suppress("ObjectPropertyName")
private var _Crop32: ImageVector? = null
