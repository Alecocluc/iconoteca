package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RotateLeft24: ImageVector
    get() {
        if (_RotateLeft24 != null) {
            return _RotateLeft24!!
        }
        _RotateLeft24 = ImageVector.Builder(
            name = "RotateLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.02f, 5f)
                horizontalLineToRelative(0.26f)
                curveToRelative(1.16f, 0.05f, 2.24f, 0.37f, 3.13f, 0.89f)
                curveTo(19.98f, 6.79f, 21f, 8.29f, 21f, 10f)
                curveToRelative(0f, 1.7f, -1.03f, 3.22f, -2.6f, 4.12f)
                curveToRelative(-0.96f, 0.55f, -2.14f, 0.88f, -3.4f, 0.88f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(5.4f, 5.4f, 0f, false, false, 2.59f, -0.64f)
                curveToRelative(1.15f, -0.63f, 1.91f, -1.68f, 1.91f, -2.86f)
                reflectiveCurveToRelative(-0.76f, -2.23f, -1.91f, -2.86f)
                arcToRelative(5.36f, 5.36f, 0f, false, false, -2.37f, -0.64f)
                horizontalLineTo(8.06f)
                lineToRelative(1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 1.13f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-3f, -3f)
                lineToRelative(-0.02f, -0.02f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.02f, -1.04f)
                lineToRelative(3f, -3f)
                lineToRelative(0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, 1.13f)
                lineTo(8.06f, 5f)
                horizontalLineToRelative(6.96f)
                close()
                moveToRelative(5.37f, 15.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.25f, 0.93f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-9.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.75f, -0.44f)
                lineToRelative(16.64f, 9.64f)
                close()
                moveToRelative(-3.97f, -0.57f)
                lineTo(4.5f, 12.6f)
                verticalLineToRelative(6.9f)
                horizontalLineToRelative(11.92f)
                close()
            }
        }.build()
        return _RotateLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _RotateLeft24: ImageVector? = null
