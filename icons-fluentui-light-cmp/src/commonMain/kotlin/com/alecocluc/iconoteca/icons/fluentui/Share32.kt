package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Share32: ImageVector
    get() {
        if (_Share32 != null) {
            return _Share32!!
        }
        _Share32 = ImageVector.Builder(
            name = "Share32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-7f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.5f, 28f)
                horizontalLineToRelative(16f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-16f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(4.8f, -0.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.54f, 0.09f)
                lineToRelative(10f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.74f)
                lineToRelative(-10f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.84f, -0.37f)
                verticalLineToRelative(-5.49f)
                curveToRelative(-3.57f, 0.16f, -6.28f, 1.98f, -8.14f, 3.84f)
                arcToRelative(17.74f, 17.74f, 0f, false, false, -2.9f, 3.87f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.12f)
                arcToRelative(19.48f, 19.48f, 0f, false, true, 1.34f, -7.3f)
                curveToRelative(0.75f, -1.8f, 1.9f, -3.63f, 3.7f, -5f)
                arcTo(11.67f, 11.67f, 0f, false, true, 19f, 8f)
                verticalLineTo(2.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.3f, -0.39f)
                close()
                moveTo(20f, 8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                curveToRelative(-3.02f, 0f, -5.22f, 0.84f, -6.84f, 2.08f)
                arcToRelative(10.93f, 10.93f, 0f, false, false, -3.38f, 4.61f)
                arcToRelative(17.75f, 17.75f, 0f, false, false, -1.19f, 4.9f)
                curveToRelative(0.5f, -0.7f, 1.19f, -1.57f, 2.06f, -2.44f)
                curveTo(12.2f, 16.09f, 15.32f, 14f, 19.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.5f)
                verticalLineToRelative(4.88f)
                lineToRelative(8.75f, -7.88f)
                lineTo(20f, 3.62f)
                verticalLineTo(8.5f)
                close()
            }
        }.build()
        return _Share32!!
    }

@Suppress("ObjectPropertyName")
private var _Share32: ImageVector? = null
