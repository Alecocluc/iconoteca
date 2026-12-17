package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Sim20: ImageVector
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
                moveTo(8.5f, 9f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7f, 13.5f)
                verticalLineToRelative(-3f)
                curveTo(7f, 9.67f, 7.67f, 9f, 8.5f, 9f)
                close()
                moveTo(8f, 10.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
                moveTo(8f, 12f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(-2f)
                horizontalLineTo(8f)
                close()
                moveToRelative(3.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(0.5f)
                close()
                moveTo(7f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(7.54f)
                arcToRelative(3f, 3f, 0f, false, false, -0.88f, -2.13f)
                lineTo(12.6f, 2.88f)
                arcTo(3f, 3f, 0f, false, false, 10.46f, 2f)
                horizontalLineTo(7f)
                close()
                moveTo(5f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3.46f)
                arcToRelative(2f, 2f, 0f, false, true, 1.42f, 0.59f)
                lineToRelative(2.53f, 2.53f)
                arcTo(2f, 2f, 0f, false, true, 15f, 7.54f)
                verticalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _Sim20!!
    }

@Suppress("ObjectPropertyName")
private var _Sim20: ImageVector? = null
