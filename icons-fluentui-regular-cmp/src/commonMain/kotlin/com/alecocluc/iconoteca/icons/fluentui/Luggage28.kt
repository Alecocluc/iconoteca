package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Luggage28: ImageVector
    get() {
        if (_Luggage28 != null) {
            return _Luggage28!!
        }
        _Luggage28 = ImageVector.Builder(
            name = "Luggage28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 9.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-8.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 9f, 9.75f)
                close()
                moveToRelative(0.75f, -8.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(1f)
                horizontalLineTo(8.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5f, 7.5f)
                verticalLineTo(21f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3f, 3.46f)
                verticalLineToRelative(0.79f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.75f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.79f)
                curveToRelative(1.7f, -0.24f, 3f, -1.7f, 3f, -3.46f)
                verticalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 19.5f, 4f)
                horizontalLineTo(18f)
                verticalLineTo(3f)
                horizontalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-8.5f)
                close()
                moveTo(16.5f, 3f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-5f)
                verticalLineTo(3f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-8f, 2.5f)
                horizontalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(21f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-11f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
            }
        }.build()
        return _Luggage28!!
    }

@Suppress("ObjectPropertyName")
private var _Luggage28: ImageVector? = null
