package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BinFull20: ImageVector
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
                moveTo(14.93f, 2.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.18f, 0.68f)
                lineTo(4.35f, 9f)
                horizontalLineTo(8f)
                verticalLineToRelative(-0.5f)
                curveTo(8f, 7.67f, 8.67f, 7f, 9.5f, 7f)
                horizontalLineTo(12f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 15.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.18f, 0.1f, -0.34f, 0.25f, -0.43f)
                lineToRelative(12f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.68f, 0.18f)
                close()
                moveTo(16.5f, 10f)
                horizontalLineTo(3f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(-0.5f)
                close()
                moveTo(12f, 9f)
                verticalLineTo(8f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(1f, 0f)
                horizontalLineToRelative(3f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _BinFull20!!
    }

@Suppress("ObjectPropertyName")
private var _BinFull20: ImageVector? = null
