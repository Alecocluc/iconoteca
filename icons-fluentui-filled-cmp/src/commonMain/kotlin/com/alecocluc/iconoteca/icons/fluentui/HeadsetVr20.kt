package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HeadsetVr20: ImageVector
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
                moveTo(8f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(2.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.24f, 3f)
                horizontalLineToRelative(0.51f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(18f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-1.61f)
                curveToRelative(-0.86f, 0f, -1.7f, -0.34f, -2.3f, -0.95f)
                lineToRelative(-0.6f, -0.6f)
                arcToRelative(0.35f, 0.35f, 0f, false, false, -0.49f, 0f)
                lineToRelative(-0.6f, 0.6f)
                curveToRelative(-0.6f, 0.6f, -1.43f, 0.95f, -2.3f, 0.95f)
                horizontalLineToRelative(-1.6f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 13.75f)
                verticalLineTo(12f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(2f)
                curveToRelative(0.14f, -1.68f, 1.54f, -3f, 3.25f, -3f)
                horizontalLineTo(8f)
                verticalLineTo(3.5f)
                close()
                moveToRelative(2f, 5.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(5f, 10.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
                moveToRelative(7.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _HeadsetVr20!!
    }

@Suppress("ObjectPropertyName")
private var _HeadsetVr20: ImageVector? = null
