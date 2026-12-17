package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Smartwatch20: ImageVector
    get() {
        if (_Smartwatch20 != null) {
            return _Smartwatch20!!
        }
        _Smartwatch20 = ImageVector.Builder(
            name = "Smartwatch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(0.17f)
                arcTo(3f, 3f, 0f, false, true, 7f, 4f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, 1f, 0.17f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(8f)
                close()
                moveTo(7f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(7f)
                close()
                moveToRelative(0f, 11f)
                arcToRelative(3f, 3f, 0f, false, true, -1f, -0.17f)
                verticalLineTo(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-0.17f)
                arcToRelative(3f, 3f, 0f, false, true, -1f, 0.17f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _Smartwatch20!!
    }

@Suppress("ObjectPropertyName")
private var _Smartwatch20: ImageVector? = null
