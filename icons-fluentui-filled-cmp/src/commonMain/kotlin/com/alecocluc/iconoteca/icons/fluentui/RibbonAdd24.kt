package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RibbonAdd24: ImageVector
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
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(18f)
                close()
                moveToRelative(-7f, -0.5f)
                curveToRelative(0f, -1.65f, 0.62f, -3.16f, 1.63f, -4.3f)
                arcTo(7.02f, 7.02f, 0f, false, false, 4f, 9f)
                arcToRelative(7f, 7f, 0f, false, false, 12.77f, 3.96f)
                arcTo(6.5f, 6.5f, 0f, false, true, 11f, 6.5f)
                close()
                moveToRelative(5f, 8.75f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.6f, -0.68f, 0.96f, -1.18f, 0.61f)
                lineTo(11f, 19.17f)
                lineToRelative(-3.82f, 2.7f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6f, 21.24f)
                verticalLineToRelative(-6f)
                arcToRelative(7.97f, 7.97f, 0f, false, false, 10f, 0f)
                close()
            }
        }.build()
        return _RibbonAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonAdd24: ImageVector? = null
