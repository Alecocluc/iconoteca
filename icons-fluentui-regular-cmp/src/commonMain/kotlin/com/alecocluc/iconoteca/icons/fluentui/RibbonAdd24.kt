package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RibbonAdd24: ImageVector
    get() {
        if (_RibbonAdd24 != null) {
            return _RibbonAdd24!!
        }
        _RibbonAdd24 = ImageVector.Builder(
            name = "RibbonAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(18f, 7f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(17f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(18f)
                close()
                moveToRelative(-7f, -5f)
                curveToRelative(0.56f, 0f, 1.1f, 0.07f, 1.63f, 0.2f)
                curveToRelative(-0.36f, 0.4f, -0.67f, 0.85f, -0.92f, 1.35f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 3.47f, 9.03f)
                curveToRelative(0.5f, 0.19f, 1.04f, 0.32f, 1.6f, 0.38f)
                curveToRelative(-0.24f, 0.33f, -0.5f, 0.65f, -0.78f, 0.94f)
                verticalLineToRelative(7.35f)
                curveToRelative(0f, 0.57f, -0.6f, 0.92f, -1.1f, 0.67f)
                lineToRelative(-0.08f, -0.06f)
                lineTo(11f, 19.17f)
                lineToRelative(-3.82f, 2.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.17f, -0.52f)
                verticalLineToRelative(-0.1f)
                lineTo(6f, 13.9f)
                arcTo(7f, 7f, 0f, false, true, 11f, 2f)
                close()
                moveToRelative(3.5f, 17.8f)
                verticalLineToRelative(-4.74f)
                arcToRelative(6.97f, 6.97f, 0f, false, true, -7f, 0f)
                verticalLineToRelative(4.74f)
                lineToRelative(3.07f, -2.16f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.76f, -0.06f)
                lineToRelative(0.1f, 0.06f)
                lineToRelative(3.07f, 2.16f)
                close()
            }
        }.build()
        return _RibbonAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonAdd24: ImageVector? = null
