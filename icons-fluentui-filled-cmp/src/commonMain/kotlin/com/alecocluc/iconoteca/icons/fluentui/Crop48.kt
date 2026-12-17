package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Crop48: ImageVector
    get() {
        if (_Crop48 != null) {
            return _Crop48!!
        }
        _Crop48 = ImageVector.Builder(
            name = "Crop48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineTo(11f)
                verticalLineToRelative(16.25f)
                arcTo(6.75f, 6.75f, 0f, false, false, 17.75f, 37f)
                horizontalLineTo(34f)
                verticalLineToRelative(5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineTo(37f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineTo(17.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 14f, 30.25f)
                verticalLineTo(5.5f)
                close()
                moveToRelative(20f, 12.25f)
                verticalLineTo(32f)
                horizontalLineToRelative(3f)
                verticalLineTo(17.75f)
                arcTo(6.75f, 6.75f, 0f, false, false, 30.25f, 11f)
                horizontalLineTo(16f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(14.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 34f, 17.75f)
                close()
            }
        }.build()
        return _Crop48!!
    }

@Suppress("ObjectPropertyName")
private var _Crop48: ImageVector? = null
