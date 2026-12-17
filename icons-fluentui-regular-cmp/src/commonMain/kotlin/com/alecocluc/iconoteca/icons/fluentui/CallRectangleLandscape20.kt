package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CallRectangleLandscape20: ImageVector
    get() {
        if (_CallRectangleLandscape20 != null) {
            return _CallRectangleLandscape20!!
        }
        _CallRectangleLandscape20 = ImageVector.Builder(
            name = "CallRectangleLandscape20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 4f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(5f)
                close()
                moveTo(3f, 7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7f)
                close()
                moveToRelative(3.6f, 1.21f)
                arcTo(7.8f, 7.8f, 0f, false, true, 10f, 7.5f)
                curveToRelative(1.3f, 0f, 2.5f, 0.26f, 3.4f, 0.71f)
                curveToRelative(0.87f, 0.44f, 1.6f, 1.13f, 1.6f, 2.04f)
                verticalLineToRelative(0.74f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.65f, 1.5f)
                lineToRelative(-0.71f, -0.07f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.3f, -1.1f)
                lineToRelative(-0.29f, -1.06f)
                lineToRelative(-0.02f, -0.08f)
                verticalLineToRelative(-0.02f)
                curveToRelative(-0.07f, -0.04f, -0.32f, -0.16f, -1.03f, -0.16f)
                curveToRelative(-0.7f, 0f, -0.96f, 0.12f, -1.03f, 0.16f)
                verticalLineToRelative(0.02f)
                lineToRelative(-0.02f, 0.08f)
                lineToRelative(-0.29f, 1.05f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.3f, 1.1f)
                lineToRelative(-0.71f, 0.08f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 10.99f)
                verticalLineToRelative(-0.74f)
                curveToRelative(0f, -0.91f, 0.73f, -1.6f, 1.6f, -2.04f)
                close()
            }
        }.build()
        return _CallRectangleLandscape20!!
    }

@Suppress("ObjectPropertyName")
private var _CallRectangleLandscape20: ImageVector? = null
