package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SplitVertical12: ImageVector
    get() {
        if (_SplitVertical12 != null) {
            return _SplitVertical12!!
        }
        _SplitVertical12 = ImageVector.Builder(
            name = "SplitVertical12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(-5f, 2f)
                curveTo(1f, 2.67f, 1.67f, 2f, 2.5f, 2f)
                horizontalLineTo(4f)
                verticalLineToRelative(8f)
                horizontalLineTo(2.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 1f, 8.5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(7f, 10f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveTo(10f, 2.67f, 9.33f, 2f, 8.5f, 2f)
                horizontalLineTo(7f)
                verticalLineToRelative(8f)
                close()
            }
        }.build()
        return _SplitVertical12!!
    }

@Suppress("ObjectPropertyName")
private var _SplitVertical12: ImageVector? = null
