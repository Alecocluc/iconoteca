package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PositionToFront20: ImageVector
    get() {
        if (_PositionToFront20 != null) {
            return _PositionToFront20!!
        }
        _PositionToFront20 = ImageVector.Builder(
            name = "PositionToFront20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.17f, 0.01f, -0.34f, 0.04f, -0.5f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1.04f)
                curveTo(7.16f, 4f, 7.33f, 4f, 7.5f, 4f)
                horizontalLineTo(8f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(9f, 16f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.17f, 0f, 0.34f, -0.01f, 0.5f, -0.04f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-1.04f)
                curveToRelative(0.03f, -0.16f, 0.04f, -0.33f, 0.04f, -0.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveTo(5f, 7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 5f)
                horizontalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 7.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 12.5f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(2.28f, -1.48f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.26f, 1.26f)
                lineToRelative(1.26f, -1.26f)
                close()
                moveTo(6f, 10.29f)
                lineTo(10.3f, 6f)
                horizontalLineTo(8.7f)
                lineTo(6f, 8.7f)
                verticalLineToRelative(1.6f)
                close()
                moveTo(11.7f, 6f)
                lineTo(6f, 11.7f)
                verticalLineToRelative(0.8f)
                curveToRelative(0f, 0.23f, 0.05f, 0.45f, 0.15f, 0.65f)
                lineToRelative(7f, -7f)
                arcTo(1.5f, 1.5f, 0f, false, false, 12.5f, 6f)
                horizontalLineToRelative(-0.8f)
                close()
                moveToRelative(-4.2f, 8f)
                horizontalLineToRelative(0.8f)
                lineTo(14f, 8.3f)
                verticalLineToRelative(-0.8f)
                curveToRelative(0f, -0.23f, -0.05f, -0.45f, -0.15f, -0.65f)
                lineToRelative(-7f, 7f)
                curveToRelative(0.2f, 0.1f, 0.42f, 0.15f, 0.65f, 0.15f)
                close()
                moveToRelative(2.2f, 0f)
                horizontalLineToRelative(1.6f)
                lineToRelative(2.7f, -2.7f)
                verticalLineTo(9.7f)
                lineTo(9.7f, 14f)
                close()
                moveToRelative(3.02f, -0.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.26f, -1.26f)
                lineToRelative(-1.26f, 1.26f)
                close()
            }
        }.build()
        return _PositionToFront20!!
    }

@Suppress("ObjectPropertyName")
private var _PositionToFront20: ImageVector? = null
