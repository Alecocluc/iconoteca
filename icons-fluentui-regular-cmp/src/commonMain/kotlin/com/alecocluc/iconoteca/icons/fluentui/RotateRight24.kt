package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RotateRight24: ImageVector
    get() {
        if (_RotateRight24 != null) {
            return _RotateRight24!!
        }
        _RotateRight24 = ImageVector.Builder(
            name = "RotateRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.98f, 5f)
                horizontalLineToRelative(-0.26f)
                arcToRelative(6.79f, 6.79f, 0f, false, false, -3.13f, 0.89f)
                arcTo(4.82f, 4.82f, 0f, false, false, 3f, 10f)
                curveToRelative(0f, 1.7f, 1.03f, 3.22f, 2.6f, 4.12f)
                curveToRelative(0.96f, 0.55f, 2.14f, 0.88f, 3.4f, 0.88f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9f)
                arcToRelative(5.4f, 5.4f, 0f, false, true, -2.59f, -0.64f)
                curveTo(5.26f, 12.23f, 4.5f, 11.18f, 4.5f, 10f)
                reflectiveCurveToRelative(0.76f, -2.23f, 1.91f, -2.86f)
                curveToRelative(0.68f, -0.37f, 1.49f, -0.6f, 2.37f, -0.64f)
                horizontalLineToRelative(7.16f)
                lineToRelative(-1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.98f, 1.13f)
                lineToRelative(0.08f, -0.07f)
                lineToRelative(3f, -3f)
                lineToRelative(0.02f, -0.02f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.02f, -1.04f)
                lineToRelative(-3f, -3f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 1.13f)
                lineTo(15.94f, 5f)
                horizontalLineTo(8.98f)
                close()
                moveTo(3.61f, 20.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.25f, 0.93f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-9.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.75f, -0.44f)
                lineTo(3.6f, 20.07f)
                close()
                moveToRelative(3.97f, -0.57f)
                lineToRelative(11.92f, -6.9f)
                verticalLineToRelative(6.9f)
                horizontalLineTo(7.58f)
                close()
            }
        }.build()
        return _RotateRight24!!
    }

@Suppress("ObjectPropertyName")
private var _RotateRight24: ImageVector? = null
