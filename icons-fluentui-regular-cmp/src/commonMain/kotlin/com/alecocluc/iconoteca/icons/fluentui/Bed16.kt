package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Bed16: ImageVector
    get() {
        if (_Bed16 != null) {
            return _Bed16!!
        }
        _Bed16 = ImageVector.Builder(
            name = "Bed16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 2f)
                horizontalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13f, 4.5f)
                verticalLineToRelative(1.55f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, 2.45f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(2f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -1.2f, 0.86f, -2.22f, 2f, -2.45f)
                verticalLineTo(4.5f)
                close()
                moveTo(2f, 10f)
                horizontalLineToRelative(12f)
                verticalLineTo(8.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveTo(2.67f, 7f, 2f, 7.67f, 2f, 8.5f)
                verticalLineTo(10f)
                close()
                moveToRelative(10f, -5.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
                curveTo(4.67f, 3f, 4f, 3.67f, 4f, 4.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(7f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(1f)
                verticalLineTo(4.5f)
                close()
            }
        }.build()
        return _Bed16!!
    }

@Suppress("ObjectPropertyName")
private var _Bed16: ImageVector? = null
