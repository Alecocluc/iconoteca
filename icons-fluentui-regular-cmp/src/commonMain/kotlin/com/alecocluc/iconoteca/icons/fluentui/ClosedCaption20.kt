package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClosedCaption20: ImageVector
    get() {
        if (_ClosedCaption20 != null) {
            return _ClosedCaption20!!
        }
        _ClosedCaption20 = ImageVector.Builder(
            name = "ClosedCaption20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.4f, 7.24f)
                curveToRelative(0.82f, -0.41f, 1.8f, -0.24f, 2.45f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.71f)
                arcToRelative(1.12f, 1.12f, 0f, false, false, -1.3f, -0.22f)
                curveTo(6.44f, 8.34f, 6f, 8.9f, 6f, 10f)
                reflectiveCurveToRelative(0.44f, 1.66f, 0.85f, 1.87f)
                curveToRelative(0.43f, 0.21f, 0.95f, 0.13f, 1.3f, -0.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                curveToRelative(-0.65f, 0.65f, -1.63f, 0.82f, -2.45f, 0.41f)
                curveTo(5.56f, 12.34f, 5f, 11.39f, 5f, 10f)
                curveToRelative(0f, -1.39f, 0.56f, -2.34f, 1.4f, -2.76f)
                close()
                moveToRelative(7.95f, 0.4f)
                arcToRelative(2.12f, 2.12f, 0f, false, false, -2.45f, -0.4f)
                curveToRelative(-0.84f, 0.42f, -1.4f, 1.37f, -1.4f, 2.76f)
                curveToRelative(0f, 1.39f, 0.56f, 2.34f, 1.4f, 2.76f)
                curveToRelative(0.82f, 0.41f, 1.8f, 0.24f, 2.45f, -0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.71f)
                curveToRelative(-0.35f, 0.35f, -0.87f, 0.43f, -1.3f, 0.22f)
                curveToRelative(-0.41f, -0.21f, -0.85f, -0.76f, -0.85f, -1.87f)
                reflectiveCurveToRelative(0.44f, -1.66f, 0.85f, -1.87f)
                curveToRelative(0.43f, -0.21f, 0.95f, -0.13f, 1.3f, 0.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                close()
                moveTo(2f, 7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(7f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _ClosedCaption20!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaption20: ImageVector? = null
