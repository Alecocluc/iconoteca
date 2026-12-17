package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SplitHorizontal24: ImageVector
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
                moveTo(20f, 4.25f)
                curveTo(20f, 3.01f, 19f, 2f, 17.75f, 2f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 2f, 4f, 3f, 4f, 4.25f)
                verticalLineTo(10f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(4.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(10f)
                horizontalLineTo(20f)
                verticalLineTo(4.25f)
                close()
                moveToRelative(-14.5f, 15f)
                verticalLineTo(13.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(5.75f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(13.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(5.75f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _SplitHorizontal24!!
    }

@Suppress("ObjectPropertyName")
private var _SplitHorizontal24: ImageVector? = null
