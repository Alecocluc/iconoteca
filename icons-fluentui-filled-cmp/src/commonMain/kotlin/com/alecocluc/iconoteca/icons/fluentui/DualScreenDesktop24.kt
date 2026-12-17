package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DualScreenDesktop24: ImageVector
    get() {
        if (_DualScreenDesktop24 != null) {
            return _DualScreenDesktop24!!
        }
        _DualScreenDesktop24 = ImageVector.Builder(
            name = "DualScreenDesktop24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 10f)
                verticalLineToRelative(12f)
                horizontalLineTo(3.75f)
                curveToRelative(-0.92f, 0f, -1.67f, -0.7f, -1.74f, -1.6f)
                lineTo(2f, 20.24f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.92f, 0.7f, -1.67f, 1.6f, -1.74f)
                lineToRelative(0.15f, -0.01f)
                horizontalLineTo(7.5f)
                close()
                moveToRelative(4.75f, 0f)
                curveToRelative(0.92f, 0f, 1.67f, 0.7f, 1.74f, 1.6f)
                lineToRelative(0.01f, 0.15f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.92f, -0.7f, 1.67f, -1.6f, 1.74f)
                lineToRelative(-0.15f, 0.01f)
                horizontalLineTo(8.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(3.75f)
                close()
                moveToRelative(-1.6f, 8.5f)
                horizontalLineToRelative(-0.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(0.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                close()
                moveToRelative(-4.76f, 0f)
                horizontalLineToRelative(-0.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                close()
                moveTo(19.75f, 2f)
                curveToRelative(1.2f, 0f, 2.17f, 0.93f, 2.24f, 2.1f)
                lineToRelative(0.01f, 0.15f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.2f, -0.93f, 2.17f, -2.1f, 2.24f)
                lineToRelative(-0.15f, 0.01f)
                horizontalLineTo(17f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(-2f)
                horizontalLineTo(15f)
                verticalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.66f, 9f)
                horizontalLineTo(4f)
                verticalLineTo(4.25f)
                curveToRelative(0f, -1.2f, 0.93f, -2.17f, 2.1f, -2.24f)
                lineTo(6.25f, 2f)
                horizontalLineToRelative(13.5f)
                close()
            }
        }.build()
        return _DualScreenDesktop24!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenDesktop24: ImageVector? = null
