package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GasPropane16: ImageVector
    get() {
        if (_GasPropane16 != null) {
            return _GasPropane16!!
        }
        _GasPropane16 = ImageVector.Builder(
            name = "GasPropane16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 11.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 11.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1.5f)
                close()
                moveTo(11.5f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(11f)
                verticalLineToRelative(3.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, 2.45f)
                verticalLineTo(9f)
                horizontalLineTo(3f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -1.2f, 0.86f, -2.22f, 2f, -2.45f)
                verticalLineTo(2f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(7f)
                close()
                moveTo(6f, 5f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                verticalLineToRelative(1f)
                horizontalLineTo(10f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _GasPropane16!!
    }

@Suppress("ObjectPropertyName")
private var _GasPropane16: ImageVector? = null
