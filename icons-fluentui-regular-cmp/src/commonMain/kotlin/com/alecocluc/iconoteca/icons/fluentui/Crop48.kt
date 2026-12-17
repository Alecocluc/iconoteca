package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Crop48: ImageVector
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
                moveTo(14f, 5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(6.25f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(6.25f)
                verticalLineToRelative(16.25f)
                curveToRelative(0f, 3.45f, 2.8f, 6.25f, 6.25f, 6.25f)
                horizontalLineTo(34f)
                verticalLineToRelative(6.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(36.5f)
                horizontalLineToRelative(6.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 14f, 30.25f)
                verticalLineToRelative(-25f)
                close()
                moveToRelative(20f, 12.5f)
                verticalLineTo(32f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(17.75f)
                curveToRelative(0f, -3.45f, -2.8f, -6.25f, -6.25f, -6.25f)
                horizontalLineTo(16f)
                verticalLineTo(14f)
                horizontalLineToRelative(14.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 34f, 17.75f)
                close()
            }
        }.build()
        return _Crop48!!
    }

@Suppress("ObjectPropertyName")
private var _Crop48: ImageVector? = null
