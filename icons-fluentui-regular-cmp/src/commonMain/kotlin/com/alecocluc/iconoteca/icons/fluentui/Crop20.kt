package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Crop20: ImageVector
    get() {
        if (_Crop20 != null) {
            return _Crop20!!
        }
        _Crop20 = ImageVector.Builder(
            name = "Crop20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(5f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(5f)
                verticalLineToRelative(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 15f)
                horizontalLineTo(14f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-10f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 12.5f)
                verticalLineToRelative(-10f)
                close()
                moveToRelative(8f, 5f)
                verticalLineTo(13f)
                horizontalLineToRelative(1f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 5f)
                horizontalLineTo(7f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _Crop20!!
    }

@Suppress("ObjectPropertyName")
private var _Crop20: ImageVector? = null
