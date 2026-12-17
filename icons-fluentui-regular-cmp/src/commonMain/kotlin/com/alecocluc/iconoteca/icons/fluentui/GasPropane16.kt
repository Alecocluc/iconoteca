package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GasPropane16: ImageVector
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
                moveTo(11.5f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(11f)
                verticalLineToRelative(3.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, 2.45f)
                verticalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 11.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -1.2f, 0.86f, -2.22f, 2f, -2.45f)
                verticalLineTo(2f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(7f)
                close()
                moveTo(4f, 11.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(10f)
                horizontalLineTo(4f)
                verticalLineToRelative(1.5f)
                close()
                moveTo(5.5f, 6f)
                curveTo(4.67f, 6f, 4f, 6.67f, 4f, 7.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(8f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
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
