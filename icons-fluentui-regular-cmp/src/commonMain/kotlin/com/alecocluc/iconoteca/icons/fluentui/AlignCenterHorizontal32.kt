package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlignCenterHorizontal32: ImageVector
    get() {
        if (_AlignCenterHorizontal32 != null) {
            return _AlignCenterHorizontal32!!
        }
        _AlignCenterHorizontal32 = ImageVector.Builder(
            name = "AlignCenterHorizontal32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(30f, 16f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, -3.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(6.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-3f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 23.5f)
                verticalLineTo(17f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2f)
                verticalLineTo(8.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 8.5f, 5f)
                horizontalLineToRelative(3f)
                arcTo(3.5f, 3.5f, 0f, false, true, 15f, 8.5f)
                verticalLineTo(15f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 20.5f, 8f)
                horizontalLineToRelative(3f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineTo(15f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveToRelative(-5f, -4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-9f)
                close()
                moveTo(11.5f, 7f)
                horizontalLineToRelative(-3f)
                curveTo(7.67f, 7f, 7f, 7.67f, 7f, 8.5f)
                verticalLineToRelative(15f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-15f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
            }
        }.build()
        return _AlignCenterHorizontal32!!
    }

@Suppress("ObjectPropertyName")
private var _AlignCenterHorizontal32: ImageVector? = null
