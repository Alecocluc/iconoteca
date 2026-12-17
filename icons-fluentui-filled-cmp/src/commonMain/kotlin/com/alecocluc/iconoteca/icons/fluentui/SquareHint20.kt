package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SquareHint20: ImageVector
    get() {
        if (_SquareHint20 != null) {
            return _SquareHint20!!
        }
        _SquareHint20 = ImageVector.Builder(
            name = "SquareHint20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.25f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.5f)
                close()
                moveTo(3f, 10.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(5.5f, 5.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(7f, -5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(-9.5f, -7f)
                arcTo(0.75f, 0.75f, 0f, false, false, 5.25f, 3f)
                curveTo(4.01f, 3f, 3f, 4f, 3f, 5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                reflectiveCurveTo(6f, 4.16f, 6f, 3.75f)
                close()
                moveTo(5.25f, 17f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                curveTo(3f, 15.99f, 4f, 17f, 5.25f, 17f)
                close()
                moveTo(14f, 3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                curveTo(15.99f, 3f, 17f, 4f, 17f, 5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(14.75f, 17f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                close()
            }
        }.build()
        return _SquareHint20!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHint20: ImageVector? = null
