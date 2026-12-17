package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Backpack12: ImageVector
    get() {
        if (_Backpack12 != null) {
            return _Backpack12!!
        }
        _Backpack12 = ImageVector.Builder(
            name = "Backpack12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(4.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(-0.44f, -4.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(-1f)
                curveTo(4f, 1.67f, 4.67f, 1f, 5.5f, 1f)
                horizontalLineToRelative(1f)
                curveTo(7.33f, 1f, 8f, 1.67f, 8f, 2.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-0.06f)
                arcTo(4f, 4f, 0f, false, true, 10f, 7f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 9.5f)
                verticalLineTo(7f)
                arcToRelative(4f, 4f, 0f, false, true, 2.06f, -3.5f)
                close()
                moveToRelative(0.94f, -1f)
                verticalLineToRelative(0.63f)
                arcToRelative(4f, 4f, 0f, false, true, 2f, 0f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
                moveTo(3f, 7f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -6f, 0f)
                close()
            }
        }.build()
        return _Backpack12!!
    }

@Suppress("ObjectPropertyName")
private var _Backpack12: ImageVector? = null
