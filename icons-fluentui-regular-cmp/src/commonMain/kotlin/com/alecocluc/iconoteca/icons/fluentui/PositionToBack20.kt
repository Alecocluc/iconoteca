package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PositionToBack20: ImageVector
    get() {
        if (_PositionToBack20 != null) {
            return _PositionToBack20!!
        }
        _PositionToBack20 = ImageVector.Builder(
            name = "PositionToBack20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 14f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(2f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(5f, 9f)
                verticalLineToRelative(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 15f)
                horizontalLineTo(11f)
                verticalLineToRelative(-1f)
                horizontalLineTo(9.7f)
                lineToRelative(1.67f, -1.66f)
                curveToRelative(0.23f, -0.4f, 0.57f, -0.74f, 0.97f, -0.97f)
                lineTo(14f, 9.7f)
                verticalLineTo(11f)
                horizontalLineToRelative(1f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 5f)
                horizontalLineTo(9f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1.3f)
                lineTo(8.62f, 7.66f)
                curveToRelative(-0.23f, 0.4f, -0.57f, 0.74f, -0.97f, 0.97f)
                lineTo(6f, 10.3f)
                verticalLineTo(9f)
                horizontalLineTo(5f)
                close()
                moveToRelative(6.7f, -3f)
                horizontalLineToRelative(0.8f)
                curveToRelative(0.23f, 0f, 0.45f, 0.05f, 0.65f, 0.15f)
                lineToRelative(-7f, 7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 12.5f)
                verticalLineToRelative(-0.8f)
                lineTo(11.7f, 6f)
                close()
                moveToRelative(-4.2f, 8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.65f, -0.15f)
                lineToRelative(7f, -7f)
                curveToRelative(0.1f, 0.2f, 0.15f, 0.42f, 0.15f, 0.65f)
                verticalLineToRelative(0.8f)
                lineTo(8.3f, 14f)
                horizontalLineToRelative(-0.8f)
                close()
                moveTo(1f, 3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3f)
                close()
                moveToRelative(2f, -1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _PositionToBack20!!
    }

@Suppress("ObjectPropertyName")
private var _PositionToBack20: ImageVector? = null
