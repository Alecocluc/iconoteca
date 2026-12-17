package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Smartwatch24: ImageVector
    get() {
        if (_Smartwatch24 != null) {
            return _Smartwatch24!!
        }
        _Smartwatch24 = ImageVector.Builder(
            name = "Smartwatch24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(1.3f)
                curveToRelative(0.46f, -0.2f, 0.97f, -0.3f, 1.5f, -0.3f)
                horizontalLineToRelative(6f)
                curveToRelative(0.53f, 0f, 1.04f, 0.1f, 1.5f, 0.3f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(9f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(9f)
                close()
                moveToRelative(0f, 13f)
                curveToRelative(-0.53f, 0f, -1.04f, -0.1f, -1.5f, -0.3f)
                verticalLineTo(20f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-1.3f)
                curveToRelative(-0.46f, 0.2f, -0.97f, 0.3f, -1.5f, 0.3f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _Smartwatch24!!
    }

@Suppress("ObjectPropertyName")
private var _Smartwatch24: ImageVector? = null
