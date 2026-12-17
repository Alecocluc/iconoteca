package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Crop28: ImageVector
    get() {
        if (_Crop28 != null) {
            return _Crop28!!
        }
        _Crop28 = ImageVector.Builder(
            name = "Crop28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(3f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(9.75f)
                curveTo(6f, 20.1f, 7.9f, 22f, 10.25f, 22f)
                horizontalLineTo(20f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(10.25f)
                curveTo(9.01f, 20f, 8f, 19f, 8f, 17.75f)
                verticalLineTo(3f)
                close()
                moveToRelative(12f, 7.25f)
                verticalLineTo(19f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-8.75f)
                curveTo(22f, 7.9f, 20.1f, 6f, 17.75f, 6f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8.75f)
                curveTo(18.99f, 8f, 20f, 9f, 20f, 10.25f)
                close()
            }
        }.build()
        return _Crop28!!
    }

@Suppress("ObjectPropertyName")
private var _Crop28: ImageVector? = null
