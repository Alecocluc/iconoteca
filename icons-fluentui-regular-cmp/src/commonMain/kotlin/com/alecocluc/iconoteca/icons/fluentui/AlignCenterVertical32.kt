package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlignCenterVertical32: ImageVector
    get() {
        if (_AlignCenterVertical32 != null) {
            return _AlignCenterVertical32!!
        }
        _AlignCenterVertical32 = ImageVector.Builder(
            name = "AlignCenterVertical32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 30f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-3.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 8f, 23.5f)
                verticalLineToRelative(-3f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, -3.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(-2f)
                horizontalLineTo(8.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 11.5f)
                verticalLineToRelative(-3f)
                arcTo(3.5f, 3.5f, 0f, false, true, 8.5f, 5f)
                horizontalLineTo(15f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 27f, 8.5f)
                verticalLineToRelative(3f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(3f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                close()
                moveToRelative(4.5f, -5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                close()
                moveTo(25f, 11.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-15f)
                curveTo(7.67f, 7f, 7f, 7.67f, 7f, 8.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(15f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                close()
            }
        }.build()
        return _AlignCenterVertical32!!
    }

@Suppress("ObjectPropertyName")
private var _AlignCenterVertical32: ImageVector? = null
