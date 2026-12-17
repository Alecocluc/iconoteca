package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Crop28: ImageVector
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
                moveTo(8f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(6.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(9.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineTo(20f)
                verticalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(21.5f)
                horizontalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-15f)
                curveTo(9.01f, 20f, 8f, 19f, 8f, 17.75f)
                verticalLineToRelative(-15f)
                close()
                moveToRelative(12f, 7.5f)
                verticalLineTo(19f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-8.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineTo(9f)
                verticalLineTo(8f)
                horizontalLineToRelative(8.75f)
                curveTo(18.99f, 8f, 20f, 9f, 20f, 10.25f)
                close()
            }
        }.build()
        return _Crop28!!
    }

@Suppress("ObjectPropertyName")
private var _Crop28: ImageVector? = null
