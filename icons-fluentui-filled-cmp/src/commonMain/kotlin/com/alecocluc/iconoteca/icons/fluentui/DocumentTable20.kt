package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentTable20: ImageVector
    get() {
        if (_DocumentTable20 != null) {
            return _DocumentTable20!!
        }
        _DocumentTable20 = ImageVector.Builder(
            name = "DocumentTable20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 15f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(9f)
                close()
                moveToRelative(4f, -4.5f)
                verticalLineTo(12f)
                horizontalLineTo(9f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveTo(7f, 13f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(13f)
                close()
                moveToRelative(1f, -1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(2f, -5.5f)
                verticalLineTo(2f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(-4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10f, 6.5f)
                close()
                moveToRelative(-4f, 4f)
                curveTo(6f, 9.67f, 6.67f, 9f, 7.5f, 9f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 14.5f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(5f, -4f)
                verticalLineTo(2.25f)
                lineTo(15.75f, 7f)
                horizontalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _DocumentTable20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentTable20: ImageVector? = null
