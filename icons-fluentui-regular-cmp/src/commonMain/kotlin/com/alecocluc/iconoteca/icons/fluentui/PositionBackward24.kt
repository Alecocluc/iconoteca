package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PositionBackward24: ImageVector
    get() {
        if (_PositionBackward24 != null) {
            return _PositionBackward24!!
        }
        _PositionBackward24 = ImageVector.Builder(
            name = "PositionBackward24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 16.5f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 13.25f)
                verticalLineToRelative(-8f)
                curveTo(2f, 3.45f, 3.46f, 2f, 5.25f, 2f)
                horizontalLineToRelative(8f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(-1.65f)
                lineToRelative(0.15f, -0.15f)
                verticalLineToRelative(-1.1f)
                curveToRelative(0f, -0.23f, -0.04f, -0.45f, -0.13f, -0.65f)
                lineToRelative(-1.9f, 1.9f)
                horizontalLineToRelative(-2.12f)
                lineToRelative(2.92f, -2.92f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.52f, -0.08f)
                horizontalLineToRelative(-1.28f)
                lineTo(3.5f, 11.97f)
                verticalLineToRelative(1.28f)
                curveToRelative(0f, 0.18f, 0.03f, 0.36f, 0.08f, 0.52f)
                lineToRelative(2.92f, -2.92f)
                verticalLineToRelative(2.12f)
                lineToRelative(-1.9f, 1.9f)
                curveToRelative(0.2f, 0.09f, 0.42f, 0.13f, 0.65f, 0.13f)
                horizontalLineToRelative(1.1f)
                lineToRelative(0.15f, -0.15f)
                verticalLineToRelative(1.65f)
                close()
                moveToRelative(3.35f, -13f)
                horizontalLineTo(7.97f)
                lineTo(3.5f, 7.97f)
                verticalLineToRelative(1.88f)
                lineTo(9.85f, 3.5f)
                close()
                moveToRelative(-4f, 0f)
                horizontalLineToRelative(-0.6f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(0.6f)
                lineTo(5.85f, 3.5f)
                close()
                moveTo(22f, 18.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-8f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.25f, -3.25f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(8f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(-3.25f, 1.75f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-8f)
                curveTo(9.78f, 9f, 9f, 9.78f, 9f, 10.75f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(8f)
                close()
            }
        }.build()
        return _PositionBackward24!!
    }

@Suppress("ObjectPropertyName")
private var _PositionBackward24: ImageVector? = null
