package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EyeTracking20: ImageVector
    get() {
        if (_EyeTracking20 != null) {
            return _EyeTracking20!!
        }
        _EyeTracking20 = ImageVector.Builder(
            name = "EyeTracking20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(0f, 11f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 15.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3f)
                close()
                moveTo(15.5f, 3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 2f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                close()
                moveTo(17f, 15.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(-10f, -4f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(-5.05f, 0.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.9f, -0.44f)
                lineToRelative(0.45f, 0.22f)
                lineToRelative(-0.45f, -0.22f)
                verticalLineToRelative(-0.01f)
                lineToRelative(0.01f, -0.01f)
                arcToRelative(2.1f, 2.1f, 0f, false, true, 0.08f, -0.14f)
                lineToRelative(0.25f, -0.38f)
                arcTo(6.85f, 6.85f, 0f, false, true, 10f, 6f)
                arcToRelative(6.85f, 6.85f, 0f, false, true, 5.62f, 2.74f)
                arcToRelative(5.13f, 5.13f, 0f, false, true, 0.33f, 0.52f)
                verticalLineToRelative(0.01f)
                lineToRelative(-0.44f, 0.23f)
                lineToRelative(0.45f, -0.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.9f, 0.45f)
                verticalLineTo(9.7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.25f, -0.39f)
                arcTo(5.86f, 5.86f, 0f, false, false, 10f, 7f)
                arcToRelative(5.86f, 5.86f, 0f, false, false, -4.8f, 2.32f)
                arcToRelative(4.14f, 4.14f, 0f, false, false, -0.24f, 0.39f)
                lineToRelative(-0.01f, 0.01f)
                close()
            }
        }.build()
        return _EyeTracking20!!
    }

@Suppress("ObjectPropertyName")
private var _EyeTracking20: ImageVector? = null
