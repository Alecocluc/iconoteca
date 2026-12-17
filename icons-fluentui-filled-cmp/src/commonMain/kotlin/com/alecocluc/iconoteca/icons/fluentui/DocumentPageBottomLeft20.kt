package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentPageBottomLeft20: ImageVector
    get() {
        if (_DocumentPageBottomLeft20 != null) {
            return _DocumentPageBottomLeft20!!
        }
        _DocumentPageBottomLeft20 = ImageVector.Builder(
            name = "DocumentPageBottomLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(7.25f, 14.5f)
                lineToRelative(0.22f, -1.5f)
                horizontalLineTo(8.7f)
                lineToRelative(-0.22f, 1.5f)
                horizontalLineTo(7.25f)
                close()
                moveTo(14.5f, 18f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(-4.57f, -6.44f)
                lineToRelative(-0.07f, 0.44f)
                horizontalLineToRelative(0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.78f)
                lineToRelative(-0.22f, 1.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.65f)
                lineToRelative(-0.16f, 1.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.99f, -0.14f)
                lineToRelative(0.14f, -0.93f)
                horizontalLineTo(7.1f)
                lineToRelative(-0.16f, 1.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.99f, -0.14f)
                lineToRelative(0.14f, -0.93f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.74f)
                lineToRelative(0.22f, -1.5f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.6f)
                lineToRelative(0.09f, -0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.99f, 0.15f)
                lineTo(7.6f, 12f)
                horizontalLineToRelative(1.24f)
                lineToRelative(0.09f, -0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.99f, 0.15f)
                close()
            }
        }.build()
        return _DocumentPageBottomLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentPageBottomLeft20: ImageVector? = null
