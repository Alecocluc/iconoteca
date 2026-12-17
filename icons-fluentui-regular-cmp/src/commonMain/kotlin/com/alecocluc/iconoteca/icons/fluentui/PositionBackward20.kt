package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PositionBackward20: ImageVector
    get() {
        if (_PositionBackward20 != null) {
            return _PositionBackward20!!
        }
        _PositionBackward20 = ImageVector.Builder(
            name = "PositionBackward20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 13f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1.7f)
                lineToRelative(-0.7f, 0.7f)
                horizontalLineToRelative(-0.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.65f, -0.15f)
                lineTo(6f, 9.71f)
                verticalLineTo(9.5f)
                curveToRelative(0f, -0.57f, 0.14f, -1.11f, 0.38f, -1.59f)
                lineToRelative(-3.23f, 3.24f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 10.5f)
                verticalLineToRelative(-0.94f)
                lineTo(9.56f, 3f)
                horizontalLineToRelative(0.94f)
                curveToRelative(0.23f, 0f, 0.45f, 0.05f, 0.65f, 0.15f)
                lineTo(7.9f, 6.38f)
                arcTo(3.49f, 3.49f, 0f, false, true, 9.5f, 6f)
                horizontalLineToRelative(0.2f)
                lineToRelative(2.15f, -2.15f)
                curveToRelative(0.1f, 0.2f, 0.15f, 0.42f, 0.15f, 0.65f)
                verticalLineToRelative(0.8f)
                lineToRelative(-0.7f, 0.7f)
                horizontalLineTo(13f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.5f, 2f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(3f, 4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(0.65f)
                lineTo(3f, 5.15f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(0f, 2.06f)
                lineTo(6.56f, 3f)
                horizontalLineToRelative(1.59f)
                lineTo(3f, 8.15f)
                verticalLineTo(6.56f)
                close()
                moveTo(7f, 9.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 7f)
                horizontalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 9.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 15.5f)
                verticalLineToRelative(-6f)
                close()
                moveTo(9.5f, 8f)
                curveTo(8.67f, 8f, 8f, 8.67f, 8f, 9.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _PositionBackward20!!
    }

@Suppress("ObjectPropertyName")
private var _PositionBackward20: ImageVector? = null
