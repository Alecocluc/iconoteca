package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCounterclockwiseInfo24: ImageVector
    get() {
        if (_ArrowCounterclockwiseInfo24 != null) {
            return _ArrowCounterclockwiseInfo24!!
        }
        _ArrowCounterclockwiseInfo24 = ImageVector.Builder(
            name = "ArrowCounterclockwiseInfo24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 12.02f)
                curveToRelative(-0.62f, -0.4f, -1.31f, -0.69f, -2.05f, -0.86f)
                arcTo(7f, 7f, 0f, false, false, 8.39f, 6f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(0.52f)
                arcTo(9f, 9f, 0f, false, true, 21f, 12f)
                verticalLineToRelative(0.02f)
                close()
                moveTo(12f, 21f)
                horizontalLineToRelative(0.02f)
                curveToRelative(-0.4f, -0.62f, -0.69f, -1.31f, -0.86f, -2.05f)
                arcToRelative(7f, 7f, 0f, false, true, -6.1f, -7.83f)
                arcToRelative(1f, 1f, 0f, true, false, -1.99f, -0.24f)
                arcTo(9f, 9f, 0f, false, false, 12f, 21f)
                close()
                moveToRelative(0f, -3.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -11f, 0f)
                close()
                moveToRelative(5.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveToRelative(0f, -7.13f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, 1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, -1.24f)
                close()
            }
        }.build()
        return _ArrowCounterclockwiseInfo24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwiseInfo24: ImageVector? = null
