package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GasPropane20: ImageVector
    get() {
        if (_GasPropane20 != null) {
            return _GasPropane20!!
        }
        _GasPropane20 = ImageVector.Builder(
            name = "GasPropane20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 14f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(2f)
                close()
                moveTo(14.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(3.17f)
                arcTo(3f, 3f, 0f, false, true, 16f, 9f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, 2f, -2.83f)
                verticalLineTo(3f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(9f)
                close()
                moveTo(7f, 6f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(5f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.5f)
                verticalLineToRelative(1f)
                horizontalLineTo(13f)
                verticalLineTo(3f)
                horizontalLineTo(7f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _GasPropane20!!
    }

@Suppress("ObjectPropertyName")
private var _GasPropane20: ImageVector? = null
