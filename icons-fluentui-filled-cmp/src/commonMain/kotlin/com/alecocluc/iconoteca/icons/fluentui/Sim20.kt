package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Sim20: ImageVector
    get() {
        if (_Sim20 != null) {
            return _Sim20!!
        }
        _Sim20 = ImageVector.Builder(
            name = "Sim20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(3.46f)
                arcToRelative(3f, 3f, 0f, false, true, 2.13f, 0.88f)
                lineToRelative(2.53f, 2.53f)
                arcTo(3f, 3f, 0f, false, true, 16f, 7.54f)
                verticalLineTo(15f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(5f)
                close()
                moveToRelative(3f, 5.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(3f)
                verticalLineTo(9f)
                horizontalLineTo(8.5f)
                curveTo(7.67f, 9f, 7f, 9.67f, 7f, 10.5f)
                close()
                moveTo(7f, 12f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(-3f)
                horizontalLineTo(7f)
                close()
                moveToRelative(4.5f, 3f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(0.5f)
                close()
            }
        }.build()
        return _Sim20!!
    }

@Suppress("ObjectPropertyName")
private var _Sim20: ImageVector? = null
