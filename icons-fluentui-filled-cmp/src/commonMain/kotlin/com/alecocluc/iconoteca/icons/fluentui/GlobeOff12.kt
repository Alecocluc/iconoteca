package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GlobeOff12: ImageVector
    get() {
        if (_GlobeOff12 != null) {
            return _GlobeOff12!!
        }
        _GlobeOff12 = ImageVector.Builder(
            name = "GlobeOff12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.13f, 2.84f)
                curveToRelative(-0.6f, 0.74f, -1f, 1.65f, -1.1f, 2.66f)
                horizontalLineTo(3f)
                curveToRelative(0.02f, -0.56f, 0.08f, -1.1f, 0.18f, -1.6f)
                lineToRelative(0.88f, 0.88f)
                curveToRelative(-0.03f, 0.23f, -0.05f, 0.47f, -0.06f, 0.72f)
                horizontalLineToRelative(0.78f)
                lineToRelative(1f, 1f)
                horizontalLineTo(4.01f)
                arcToRelative(8.4f, 8.4f, 0f, false, false, 0.76f, 3.3f)
                curveToRelative(0.5f, 0.97f, 0.98f, 1.2f, 1.23f, 1.2f)
                reflectiveCurveToRelative(0.74f, -0.23f, 1.23f, -1.2f)
                curveToRelative(0.19f, -0.4f, 0.36f, -0.85f, 0.49f, -1.38f)
                lineToRelative(0.8f, 0.81f)
                curveToRelative(-0.16f, 0.53f, -0.37f, 1f, -0.6f, 1.4f)
                arcToRelative(5f, 5f, 0f, false, false, 1.24f, -0.76f)
                lineToRelative(0.99f, 0.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-9f, -9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(0.98f, 0.99f)
                close()
                moveToRelative(5.5f, 2.66f)
                lineToRelative(-3f, -2.99f)
                lineToRelative(0.14f, -0.3f)
                curveTo(5.27f, 1.22f, 5.75f, 1f, 6f, 1f)
                reflectiveCurveToRelative(0.74f, 0.23f, 1.23f, 1.2f)
                curveToRelative(0.4f, 0.82f, 0.7f, 1.97f, 0.76f, 3.3f)
                horizontalLineToRelative(-0.37f)
                close()
                moveToRelative(2.8f, 2.81f)
                lineTo(8.97f, 6.85f)
                lineToRelative(0.02f, -0.35f)
                horizontalLineToRelative(1.98f)
                arcToRelative(4.97f, 4.97f, 0f, false, true, -0.54f, 1.81f)
                close()
                moveTo(1.03f, 6.5f)
                horizontalLineTo(3f)
                arcToRelative(8.91f, 8.91f, 0f, false, false, 1.08f, 4.12f)
                arcTo(5f, 5f, 0f, false, true, 1.02f, 6.5f)
                close()
                moveToRelative(7.96f, -1f)
                horizontalLineToRelative(1.98f)
                arcToRelative(5f, 5f, 0f, false, false, -3.06f, -4.12f)
                curveToRelative(0.6f, 1f, 1.01f, 2.46f, 1.08f, 4.12f)
                close()
            }
        }.build()
        return _GlobeOff12!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeOff12: ImageVector? = null
