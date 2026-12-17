package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ListBar24: ImageVector
    get() {
        if (_ListBar24 != null) {
            return _ListBar24!!
        }
        _ListBar24 = ImageVector.Builder(
            name = "ListBar24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 21f, 5.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.79f, -0.33f, 1.5f, -0.86f, 2f)
                curveToRelative(0.53f, 0.5f, 0.86f, 1.21f, 0.86f, 2f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.79f, -0.33f, 1.5f, -0.86f, 2f)
                curveToRelative(0.53f, 0.5f, 0.86f, 1.21f, 0.86f, 2f)
                verticalLineToRelative(1.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18.25f, 21f)
                horizontalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 18.25f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.79f, 0.33f, -1.5f, 0.86f, -2f)
                arcToRelative(2.74f, 2.74f, 0f, false, true, -0.86f, -2f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.79f, 0.33f, -1.5f, 0.86f, -2f)
                arcToRelative(2.74f, 2.74f, 0f, false, true, -0.86f, -2f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(16.5f, 1.5f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(8.75f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                close()
                moveTo(8f, 4.5f)
                horizontalLineTo(5.75f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineTo(8f)
                verticalLineToRelative(-4f)
                close()
                moveTo(8f, 10f)
                horizontalLineTo(5.75f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineTo(8f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(0f, 5.5f)
                horizontalLineTo(5.75f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineTo(8f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(1.5f, 4f)
                horizontalLineToRelative(8.75f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(0f, -5.5f)
                horizontalLineToRelative(8.75f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _ListBar24!!
    }

@Suppress("ObjectPropertyName")
private var _ListBar24: ImageVector? = null
