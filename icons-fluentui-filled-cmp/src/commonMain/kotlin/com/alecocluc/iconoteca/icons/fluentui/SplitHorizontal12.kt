package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SplitHorizontal12: ImageVector
    get() {
        if (_SplitHorizontal12 != null) {
            return _SplitHorizontal12!!
        }
        _SplitHorizontal12 = ImageVector.Builder(
            name = "SplitHorizontal12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(4f)
                horizontalLineTo(2f)
                verticalLineTo(2.5f)
                curveTo(2f, 1.67f, 2.67f, 1f, 3.5f, 1f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(2f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(9f)
                close()
                moveTo(2f, 7f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(7f)
                horizontalLineTo(2f)
                close()
            }
        }.build()
        return _SplitHorizontal12!!
    }

@Suppress("ObjectPropertyName")
private var _SplitHorizontal12: ImageVector? = null
