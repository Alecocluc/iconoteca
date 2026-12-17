package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CheckmarkLock20: ImageVector
    get() {
        if (_CheckmarkLock20 != null) {
            return _CheckmarkLock20!!
        }
        _CheckmarkLock20 = ImageVector.Builder(
            name = "CheckmarkLock20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8.33f)
                arcToRelative(3.02f, 3.02f, 0f, false, false, -1.03f, -0.94f)
                arcTo(7f, 7f, 0f, true, false, 11f, 16.93f)
                verticalLineToRelative(1f)
                arcTo(8f, 8f, 0f, true, true, 10f, 2f)
                close()
                moveToRelative(6.97f, 8.64f)
                arcTo(2f, 2f, 0f, false, true, 17.5f, 12f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, true, 3.47f, -1.36f)
                close()
                moveTo(14.5f, 13f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(0.35f, 3.37f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.3f, -0.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.3f, 0.74f)
                close()
                moveToRelative(-1.5f, -8.72f)
                curveToRelative(0.18f, 0.17f, 0.2f, 0.44f, 0.07f, 0.63f)
                lineToRelative(-0.06f, 0.07f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.64f, 0.07f)
                lineToRelative(-0.07f, -0.06f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, -0.77f)
                lineToRelative(0.07f, 0.06f)
                lineTo(9f, 11.3f)
                lineToRelative(3.65f, -3.65f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _CheckmarkLock20!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkLock20: ImageVector? = null
