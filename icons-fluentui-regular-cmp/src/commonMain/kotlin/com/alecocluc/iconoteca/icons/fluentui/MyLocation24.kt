package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MyLocation24: ImageVector
    get() {
        if (_MyLocation24 != null) {
            return _MyLocation24!!
        }
        _MyLocation24 = ImageVector.Builder(
            name = "MyLocation24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(1.79f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 6.71f, 6.71f)
                horizontalLineToRelative(1.79f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(19.46f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -6.71f, 6.71f)
                verticalLineToRelative(1.79f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(19.46f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -6.71f, -6.71f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(4.54f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 6.71f, -6.71f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(0f, 4f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
            }
        }.build()
        return _MyLocation24!!
    }

@Suppress("ObjectPropertyName")
private var _MyLocation24: ImageVector? = null
