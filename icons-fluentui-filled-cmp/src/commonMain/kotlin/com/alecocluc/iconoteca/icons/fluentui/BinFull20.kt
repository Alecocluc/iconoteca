package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BinFull20: ImageVector
    get() {
        if (_BinFull20 != null) {
            return _BinFull20!!
        }
        _BinFull20 = ImageVector.Builder(
            name = "BinFull20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.75f, 2.93f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.5f, -0.86f)
                lineToRelative(-12f, 7f)
                arcTo(0.5f, 0.5f, 0f, false, false, 2f, 9.5f)
                verticalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 18f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(17f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineTo(7f)
                horizontalLineTo(9.5f)
                curveTo(8.67f, 7f, 8f, 7.67f, 8f, 8.5f)
                verticalLineTo(9f)
                horizontalLineTo(4.35f)
                lineToRelative(10.4f, -6.07f)
                close()
                moveTo(12f, 8f)
                verticalLineToRelative(1f)
                horizontalLineTo(9f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(12f)
                close()
                moveToRelative(1f, 1f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _BinFull20!!
    }

@Suppress("ObjectPropertyName")
private var _BinFull20: ImageVector? = null
