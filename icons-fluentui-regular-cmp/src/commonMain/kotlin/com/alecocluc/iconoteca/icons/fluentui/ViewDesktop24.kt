package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ViewDesktop24: ImageVector
    get() {
        if (_ViewDesktop24 != null) {
            return _ViewDesktop24!!
        }
        _ViewDesktop24 = ImageVector.Builder(
            name = "ViewDesktop24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.75f, 3f)
                curveToRelative(1.2f, 0f, 2.17f, 0.93f, 2.24f, 2.1f)
                lineToRelative(0.01f, 0.15f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 1.2f, -0.93f, 2.17f, -2.1f, 2.25f)
                horizontalLineToRelative(-4.4f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(8.5f)
                verticalLineTo(18f)
                horizontalLineTo(4.25f)
                curveToRelative(-1.19f, 0f, -2.16f, -0.92f, -2.24f, -2.1f)
                verticalLineTo(5.26f)
                curveToRelative(0f, -1.2f, 0.92f, -2.17f, 2.09f, -2.24f)
                lineTo(4.25f, 3f)
                horizontalLineToRelative(15.5f)
                close()
                moveTo(14f, 18f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(4f)
                verticalLineTo(18f)
                close()
                moveToRelative(5.75f, -13.5f)
                horizontalLineTo(4.25f)
                curveToRelative(-0.38f, 0f, -0.7f, 0.28f, -0.74f, 0.65f)
                verticalLineToRelative(10.6f)
                curveToRelative(0f, 0.38f, 0.27f, 0.7f, 0.64f, 0.75f)
                horizontalLineToRelative(15.6f)
                curveToRelative(0.38f, 0f, 0.7f, -0.28f, 0.74f, -0.65f)
                lineToRelative(0.01f, -0.1f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -0.38f, -0.28f, -0.7f, -0.65f, -0.74f)
                lineToRelative(-0.1f, -0.01f)
                close()
                moveTo(18.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.41f)
                verticalLineToRelative(8.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0.5f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.4f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.41f, -0.5f)
                horizontalLineToRelative(9.09f)
                close()
                moveToRelative(-11f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.41f)
                verticalLineToRelative(8.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.41f, 0.5f)
                horizontalLineToRelative(-2.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, -0.4f)
                lineTo(5f, 14.5f)
                verticalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, -0.5f)
                horizontalLineToRelative(2.1f)
                close()
            }
        }.build()
        return _ViewDesktop24!!
    }

@Suppress("ObjectPropertyName")
private var _ViewDesktop24: ImageVector? = null
