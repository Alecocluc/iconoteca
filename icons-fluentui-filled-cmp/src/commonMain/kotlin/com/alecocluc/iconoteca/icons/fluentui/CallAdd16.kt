package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallAdd16: ImageVector
    get() {
        if (_CallAdd16 != null) {
            return _CallAdd16!!
        }
        _CallAdd16 = ImageVector.Builder(
            name = "CallAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(13f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(5f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(12f)
                verticalLineTo(1.5f)
                close()
                moveTo(5.76f, 7.02f)
                lineToRelative(1.07f, -0.98f)
                arcToRelative(2f, 2f, 0f, false, false, 0.52f, -2.18f)
                lineToRelative(-0.46f, -1.22f)
                arcToRelative(1.92f, 1.92f, 0f, false, false, -2.35f, -1.16f)
                curveTo(2.82f, 2f, 1.5f, 3.6f, 1.9f, 5.49f)
                arcToRelative(15.9f, 15.9f, 0f, false, false, 4.77f, 8.24f)
                curveToRelative(1.44f, 1.3f, 3.49f, 0.98f, 4.8f, -0.25f)
                curveToRelative(0.74f, -0.68f, 0.81f, -1.82f, 0.18f, -2.6f)
                lineToRelative(-0.84f, -1.01f)
                arcToRelative(2f, 2f, 0f, false, false, -2.15f, -0.64f)
                lineToRelative(-1.39f, 0.44f)
                arcToRelative(6.62f, 6.62f, 0f, false, true, -0.93f, -1.23f)
                arcToRelative(6.27f, 6.27f, 0f, false, true, -0.6f, -1.42f)
                close()
            }
        }.build()
        return _CallAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _CallAdd16: ImageVector? = null
