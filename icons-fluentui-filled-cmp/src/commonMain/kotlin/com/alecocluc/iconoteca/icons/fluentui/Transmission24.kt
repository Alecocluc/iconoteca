package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Transmission24: ImageVector
    get() {
        if (_Transmission24 != null) {
            return _Transmission24!!
        }
        _Transmission24 = ImageVector.Builder(
            name = "Transmission24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -0.75f, 5.4f)
                verticalLineToRelative(3.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(7.4f)
                arcTo(2.75f, 2.75f, 0f, false, false, 12f, 2f)
                close()
                moveTo(5.5f, 4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 6.5f)
                verticalLineToRelative(12f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                verticalLineTo(15f)
                horizontalLineTo(19f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                verticalLineTo(10f)
                horizontalLineToRelative(-2.25f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(3.75f)
                verticalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-5f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-12f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(3.75f)
                verticalLineTo(10f)
                horizontalLineTo(8f)
                verticalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 4f)
                close()
            }
        }.build()
        return _Transmission24!!
    }

@Suppress("ObjectPropertyName")
private var _Transmission24: ImageVector? = null
