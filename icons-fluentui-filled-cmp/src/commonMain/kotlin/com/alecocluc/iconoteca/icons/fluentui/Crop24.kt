package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Crop24: ImageVector
    get() {
        if (_Crop24 != null) {
            return _Crop24!!
        }
        _Crop24 = ImageVector.Builder(
            name = "Crop24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 15.5f)
                curveToRelative(0f, 0.78f, 0.6f, 1.42f, 1.36f, 1.5f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(19f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0.12f)
                verticalLineTo(19f)
                horizontalLineTo(8.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 15.7f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(5f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, -0.12f)
                verticalLineTo(15.5f)
                close()
                moveTo(8f, 5f)
                horizontalLineToRelative(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 19f, 8.3f)
                verticalLineTo(16f)
                horizontalLineToRelative(-2f)
                verticalLineTo(8.5f)
                curveToRelative(0f, -0.78f, -0.6f, -1.42f, -1.36f, -1.5f)
                horizontalLineTo(8f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _Crop24!!
    }

@Suppress("ObjectPropertyName")
private var _Crop24: ImageVector? = null
