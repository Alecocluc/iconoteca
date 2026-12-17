package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PositionForward20: ImageVector
    get() {
        if (_PositionForward20 != null) {
            return _PositionForward20!!
        }
        _PositionForward20 = ImageVector.Builder(
            name = "PositionForward20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 14f)
                verticalLineToRelative(1.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.5f, 18f)
                horizontalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 7f)
                horizontalLineTo(14f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 15.5f)
                verticalLineTo(14f)
                horizontalLineTo(7f)
                close()
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13f, 4.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 10.5f)
                verticalLineToRelative(-6f)
                close()
                moveTo(4.5f, 3f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(0.65f)
                lineTo(5.15f, 3f)
                horizontalLineTo(4.5f)
                close()
                moveToRelative(2.06f, 0f)
                lineTo(3f, 6.56f)
                verticalLineToRelative(1.59f)
                lineTo(8.15f, 3f)
                horizontalLineTo(6.56f)
                close()
                moveTo(3f, 10.5f)
                curveToRelative(0f, 0.23f, 0.05f, 0.45f, 0.15f, 0.65f)
                lineToRelative(8f, -8f)
                arcTo(1.5f, 1.5f, 0f, false, false, 10.5f, 3f)
                horizontalLineToRelative(-0.94f)
                lineTo(3f, 9.56f)
                verticalLineToRelative(0.94f)
                close()
                moveTo(4.5f, 12f)
                horizontalLineToRelative(0.8f)
                lineTo(12f, 5.3f)
                verticalLineToRelative(-0.8f)
                curveToRelative(0f, -0.23f, -0.05f, -0.45f, -0.15f, -0.65f)
                lineToRelative(-8f, 8f)
                curveToRelative(0.2f, 0.1f, 0.42f, 0.15f, 0.65f, 0.15f)
                close()
                moveToRelative(5.2f, 0f)
                horizontalLineToRelative(0.8f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-0.8f)
                lineTo(9.7f, 12f)
                close()
                moveToRelative(-1.4f, 0f)
                lineTo(12f, 8.3f)
                verticalLineTo(6.7f)
                lineTo(6.7f, 12f)
                horizontalLineToRelative(1.6f)
                close()
            }
        }.build()
        return _PositionForward20!!
    }

@Suppress("ObjectPropertyName")
private var _PositionForward20: ImageVector? = null
