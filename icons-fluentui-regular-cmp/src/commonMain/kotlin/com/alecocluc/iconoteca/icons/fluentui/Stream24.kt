package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Stream24: ImageVector
    get() {
        if (_Stream24 != null) {
            return _Stream24!!
        }
        _Stream24 = ImageVector.Builder(
            name = "Stream24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 11f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.5f, -7.5f)
                horizontalLineToRelative(0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, 9f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 9f, 12.25f)
                verticalLineTo(11f)
                close()
                moveToRelative(7.75f, -4f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -4.25f, 4.25f)
                verticalLineToRelative(1.5f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, -5.75f, 5.75f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(4f)
                curveTo(9.1f, 17f, 11f, 15.1f, 11f, 12.75f)
                verticalLineToRelative(-1.5f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 5.75f, -5.75f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveToRelative(0.5f, 3.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineTo(13f)
                arcToRelative(9f, 9f, 0f, false, true, -9f, 9f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(7f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 7.5f, -7.5f)
                verticalLineToRelative(-1.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 17.25f, 9f)
                horizontalLineToRelative(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _Stream24!!
    }

@Suppress("ObjectPropertyName")
private var _Stream24: ImageVector? = null
