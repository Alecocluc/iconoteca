package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Bed20: ImageVector
    get() {
        if (_Bed20 != null) {
            return _Bed20!!
        }
        _Bed20 = ImageVector.Builder(
            name = "Bed20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.34f)
                verticalLineToRelative(5.16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.09f)
                verticalLineTo(14f)
                horizontalLineTo(3f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.09f)
                verticalLineTo(11.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.34f, 9f)
                horizontalLineTo(15.5f)
                close()
                moveToRelative(-9f, -6f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 16f, 5.34f)
                verticalLineTo(8f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.41f, -0.5f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.41f)
                verticalLineTo(8f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.41f, -0.5f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.41f)
                verticalLineTo(8f)
                horizontalLineTo(4f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.34f, 3f)
                horizontalLineToRelative(0.16f)
                close()
            }
        }.build()
        return _Bed20!!
    }

@Suppress("ObjectPropertyName")
private var _Bed20: ImageVector? = null
