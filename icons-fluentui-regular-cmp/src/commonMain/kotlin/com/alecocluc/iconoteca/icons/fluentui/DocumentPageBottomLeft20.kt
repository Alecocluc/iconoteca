package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentPageBottomLeft20: ImageVector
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
                moveTo(10.93f, 10.56f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, -0.15f)
                lineToRelative(-0.08f, 0.59f)
                horizontalLineTo(8.61f)
                lineToRelative(0.07f, -0.44f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, -0.15f)
                lineTo(7.6f, 11f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(0.46f)
                lineToRelative(-0.22f, 1.5f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(0.59f)
                lineToRelative(-0.14f, 0.93f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0.14f)
                lineToRelative(0.15f, -1.07f)
                horizontalLineToRelative(1.24f)
                lineToRelative(-0.14f, 0.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0.14f)
                lineToRelative(0.15f, -1.07f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                lineToRelative(0.22f, -1.5f)
                horizontalLineToRelative(0.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.64f)
                lineToRelative(0.07f, -0.44f)
                close()
                moveTo(8.25f, 13.5f)
                lineToRelative(0.22f, -1.5f)
                horizontalLineTo(9.7f)
                lineToRelative(-0.22f, 1.5f)
                horizontalLineTo(8.25f)
                close()
                moveTo(14f, 18f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(0f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                close()
            }
        }.build()
        return _DocumentPageBottomLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentPageBottomLeft20: ImageVector? = null
