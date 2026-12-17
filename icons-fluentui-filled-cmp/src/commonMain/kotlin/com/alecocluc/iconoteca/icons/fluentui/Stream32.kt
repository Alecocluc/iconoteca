package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Stream32: ImageVector
    get() {
        if (_Stream32 != null) {
            return _Stream32!!
        }
        _Stream32 = ImageVector.Builder(
            name = "Stream32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.75f, 3f)
                arcTo(10.75f, 10.75f, 0f, false, false, 10f, 13.75f)
                verticalLineToRelative(1f)
                curveTo(10f, 15.99f, 9f, 17f, 7.75f, 17f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.75f, -4.75f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -4.56f, 3.7f, -8.25f, 8.25f, -8.25f)
                horizontalLineToRelative(2f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-6.5f, 11.75f)
                arcTo(6.75f, 6.75f, 0f, false, true, 21f, 8f)
                horizontalLineToRelative(6.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(21f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -4.25f, 4.25f)
                verticalLineToRelative(2f)
                arcTo(7.75f, 7.75f, 0f, false, true, 9f, 24.5f)
                horizontalLineTo(4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineTo(9f)
                curveToRelative(2.9f, 0f, 5.25f, -2.35f, 5.25f, -5.25f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(7f, 3.89f)
                arcTo(11.09f, 11.09f, 0f, false, true, 10.16f, 29.5f)
                horizontalLineToRelative(-0.91f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                horizontalLineToRelative(0.91f)
                arcToRelative(8.59f, 8.59f, 0f, false, false, 8.59f, -8.59f)
                verticalLineToRelative(-2.16f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(5.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2.39f)
                close()
            }
        }.build()
        return _Stream32!!
    }

@Suppress("ObjectPropertyName")
private var _Stream32: ImageVector? = null
