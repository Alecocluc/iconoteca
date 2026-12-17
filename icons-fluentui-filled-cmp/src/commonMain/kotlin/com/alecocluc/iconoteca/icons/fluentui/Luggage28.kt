package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Luggage28: ImageVector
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
                moveTo(9f, 2.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(18f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 23f, 7.5f)
                verticalLineTo(21f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3f, 3.46f)
                verticalLineToRelative(0.79f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.75f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.79f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 21f)
                verticalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 8.5f, 4f)
                horizontalLineTo(10f)
                verticalLineTo(3f)
                horizontalLineToRelative(-0.25f)
                arcTo(0.75f, 0.75f, 0f, false, true, 9f, 2.25f)
                close()
                moveToRelative(2.5f, 0.75f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(5f)
                verticalLineTo(3f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(9.75f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _Luggage28!!
    }

@Suppress("ObjectPropertyName")
private var _Luggage28: ImageVector? = null
