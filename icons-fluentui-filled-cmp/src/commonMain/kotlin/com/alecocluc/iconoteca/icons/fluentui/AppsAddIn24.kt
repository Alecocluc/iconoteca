package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AppsAddIn24: ImageVector
    get() {
        if (_AppsAddIn24 != null) {
            return _AppsAddIn24!!
        }
        _AppsAddIn24 = ImageVector.Builder(
            name = "AppsAddIn24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13f, 5.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-13f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 18.5f)
                verticalLineToRelative(-13f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(0.5f, 10f)
                horizontalLineTo(5f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(7.5f, 0f)
                horizontalLineTo(13f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(-8f, -8f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(6f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(7.38f, -3f)
                horizontalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -0.88f, 1f)
                horizontalLineTo(19f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -0.88f, 1f)
                horizontalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.88f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 0.88f, -1f)
                horizontalLineTo(17f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.88f, -1f)
                horizontalLineTo(18f)
                horizontalLineToRelative(-0.12f)
                close()
            }
        }.build()
        return _AppsAddIn24!!
    }

@Suppress("ObjectPropertyName")
private var _AppsAddIn24: ImageVector? = null
