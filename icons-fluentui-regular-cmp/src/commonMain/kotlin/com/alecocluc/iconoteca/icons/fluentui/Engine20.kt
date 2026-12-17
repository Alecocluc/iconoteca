package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Engine20: ImageVector
    get() {
        if (_Engine20 != null) {
            return _Engine20!!
        }
        _Engine20 = ImageVector.Builder(
            name = "Engine20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(3f)
                horizontalLineTo(3f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(10f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.88f)
                arcToRelative(2f, 2f, 0f, false, false, 0.59f, 1.41f)
                lineTo(7f, 16.71f)
                arcToRelative(1f, 1f, 0f, false, false, 0.7f, 0.29f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.89f, -0.55f)
                lineTo(14.8f, 15f)
                horizontalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-1.2f)
                lineToRelative(-0.71f, -1.45f)
                arcToRelative(1f, 1f, 0f, false, false, -0.9f, -0.55f)
                horizontalLineTo(11f)
                verticalLineTo(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1f)
                horizontalLineTo(8f)
                verticalLineTo(3f)
                close()
                moveTo(6f, 5f)
                horizontalLineToRelative(7.2f)
                lineToRelative(0.71f, 1.45f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, 0.55f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-1.2f)
                arcToRelative(1f, 1f, 0f, false, false, -0.89f, 0.55f)
                lineTo(13.2f, 16f)
                horizontalLineTo(7.71f)
                lineToRelative(-2.42f, -2.41f)
                arcToRelative(1f, 1f, 0f, false, true, -0.29f, -0.71f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(1.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _Engine20!!
    }

@Suppress("ObjectPropertyName")
private var _Engine20: ImageVector? = null
