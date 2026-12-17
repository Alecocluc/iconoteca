package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HeadsetVr20: ImageVector
    get() {
        if (_HeadsetVr20 != null) {
            return _HeadsetVr20!!
        }
        _HeadsetVr20 = ImageVector.Builder(
            name = "HeadsetVr20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.75f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(5.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(6.5f, 0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(8.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(5f)
                horizontalLineTo(5.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.24f, 3f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(2f)
                verticalLineToRelative(1.75f)
                curveTo(2f, 15.55f, 3.46f, 17f, 5.25f, 17f)
                horizontalLineToRelative(1.6f)
                curveToRelative(0.87f, 0f, 1.7f, -0.34f, 2.3f, -0.95f)
                lineToRelative(0.6f, -0.6f)
                arcToRelative(0.35f, 0.35f, 0f, false, true, 0.5f, 0f)
                lineToRelative(0.59f, 0.6f)
                curveToRelative(0.6f, 0.6f, 1.44f, 0.95f, 2.3f, 0.95f)
                horizontalLineToRelative(1.61f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(12f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(18f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3.25f, -3f)
                horizontalLineTo(12f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(17f, 8.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-1.61f)
                curveToRelative(-0.6f, 0f, -1.17f, -0.24f, -1.6f, -0.66f)
                lineToRelative(-0.59f, -0.6f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, -1.9f, 0f)
                lineToRelative(-0.6f, 0.6f)
                curveToRelative(-0.42f, 0.42f, -1f, 0.66f, -1.6f, 0.66f)
                horizontalLineToRelative(-1.6f)
                curveTo(4.01f, 16f, 3f, 15f, 3f, 13.75f)
                verticalLineToRelative(-5.5f)
                curveTo(3f, 7.01f, 4f, 6f, 5.25f, 6f)
                horizontalLineToRelative(9.5f)
                curveTo(15.99f, 6f, 17f, 7f, 17f, 8.25f)
                close()
            }
        }.build()
        return _HeadsetVr20!!
    }

@Suppress("ObjectPropertyName")
private var _HeadsetVr20: ImageVector? = null
