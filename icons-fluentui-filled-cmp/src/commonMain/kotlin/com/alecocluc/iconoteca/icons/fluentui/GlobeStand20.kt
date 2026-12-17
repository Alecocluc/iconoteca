package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GlobeStand20: ImageVector
    get() {
        if (_GlobeStand20 != null) {
            return _GlobeStand20!!
        }
        _GlobeStand20 = ImageVector.Builder(
            name = "GlobeStand20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.57f)
                arcToRelative(7f, 7f, 0f, false, true, -5.36f, 5.82f)
                curveToRelative(0.76f, -1.24f, 1.29f, -3.36f, 1.4f, -5.82f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.08f, 1.7f, -0.37f, 3.2f, -0.79f, 4.3f)
                arcToRelative(4.94f, 4.94f, 0f, false, true, -0.68f, 1.31f)
                verticalLineTo(18f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1.39f)
                arcToRelative(4.94f, 4.94f, 0f, false, true, -0.68f, -1.3f)
                curveToRelative(-0.42f, -1.1f, -0.7f, -2.6f, -0.8f, -4.31f)
                horizontalLineToRelative(-1f)
                curveToRelative(0.12f, 2.46f, 0.65f, 4.58f, 1.41f, 5.82f)
                arcTo(7f, 7f, 0f, false, true, 3.07f, 11f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(15f)
                close()
                moveTo(8.43f, 3.18f)
                curveTo(7.67f, 4.42f, 7.14f, 6.54f, 7.03f, 9f)
                horizontalLineTo(3.06f)
                arcToRelative(7f, 7f, 0f, false, true, 5.36f, -5.82f)
                close()
                moveTo(10f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.89f)
                curveToRelative(0.23f, 0.28f, 0.46f, 0.72f, 0.68f, 1.3f)
                curveToRelative(0.42f, 1.1f, 0.7f, 2.6f, 0.8f, 4.31f)
                horizontalLineTo(8.02f)
                curveToRelative(0.08f, -1.7f, 0.37f, -3.2f, 0.79f, -4.3f)
                curveToRelative(0.22f, -0.6f, 0.45f, -1.03f, 0.68f, -1.31f)
                verticalLineTo(1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(1.57f, 2.18f)
                arcTo(7f, 7f, 0f, false, true, 16.93f, 9f)
                horizontalLineToRelative(-3.95f)
                curveToRelative(-0.12f, -2.46f, -0.65f, -4.58f, -1.41f, -5.82f)
                close()
            }
        }.build()
        return _GlobeStand20!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeStand20: ImageVector? = null
