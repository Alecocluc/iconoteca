package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PuzzleCube24: ImageVector
    get() {
        if (_PuzzleCube24 != null) {
            return _PuzzleCube24!!
        }
        _PuzzleCube24 = ImageVector.Builder(
            name = "PuzzleCube24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 8.5f)
                verticalLineToRelative(9.25f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(5.5f)
                horizontalLineTo(3f)
                close()
                moveTo(8.5f, 10f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(1.5f, 4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(5.5f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(10f, 15.5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(5.5f, 0f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(15.5f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(0f, -11f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(-1.5f, 4f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-5.5f, 7f)
                verticalLineToRelative(4f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(15.5f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _PuzzleCube24!!
    }

@Suppress("ObjectPropertyName")
private var _PuzzleCube24: ImageVector? = null
