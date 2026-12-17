package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SquareMultiple24: ImageVector
    get() {
        if (_SquareMultiple24 != null) {
            return _SquareMultiple24!!
        }
        _SquareMultiple24 = ImageVector.Builder(
            name = "SquareMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.52f, 5f)
                horizontalLineTo(6f)
                curveToRelative(0.13f, -1.68f, 1.53f, -3f, 3.24f, -3f)
                horizontalLineToRelative(8f)
                arcTo(4.75f, 4.75f, 0f, false, true, 22f, 6.75f)
                verticalLineToRelative(8f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3f, 3.24f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0.85f, -0.13f, 1.5f, -0.86f, 1.5f, -1.74f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-8f)
                curveToRelative(-0.88f, 0f, -1.61f, 0.65f, -1.73f, 1.5f)
                close()
                moveTo(5.25f, 6f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 9.25f)
                verticalLineToRelative(9.5f)
                curveTo(2f, 20.55f, 3.46f, 22f, 5.25f, 22f)
                horizontalLineToRelative(9.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-9.5f)
                curveTo(18f, 7.45f, 16.55f, 6f, 14.75f, 6f)
                horizontalLineToRelative(-9.5f)
                close()
                moveTo(3.5f, 9.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _SquareMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _SquareMultiple24: ImageVector? = null
