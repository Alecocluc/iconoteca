package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SplitHorizontal24: ImageVector
    get() {
        if (_SplitHorizontal24 != null) {
            return _SplitHorizontal24!!
        }
        _SplitHorizontal24 = ImageVector.Builder(
            name = "SplitHorizontal24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.25f, 12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(18.5f)
                close()
                moveTo(17.75f, 2f)
                curveTo(18.99f, 2f, 20f, 3f, 20f, 4.25f)
                verticalLineTo(10f)
                horizontalLineTo(4f)
                verticalLineTo(4.25f)
                curveTo(4f, 3.01f, 5f, 2f, 6.25f, 2f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(4f, 19.25f)
                verticalLineTo(13.5f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(5.75f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(6.25f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                close()
            }
        }.build()
        return _SplitHorizontal24!!
    }

@Suppress("ObjectPropertyName")
private var _SplitHorizontal24: ImageVector? = null
