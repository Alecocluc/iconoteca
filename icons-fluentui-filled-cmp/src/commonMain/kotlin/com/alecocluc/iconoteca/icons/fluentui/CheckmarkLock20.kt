package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CheckmarkLock20: ImageVector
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
                arcTo(3f, 3f, 0f, false, false, 12.5f, 12f)
                verticalLineToRelative(0.06f)
                arcTo(2f, 2f, 0f, false, false, 11f, 14f)
                verticalLineToRelative(3.94f)
                arcTo(8f, 8f, 0f, true, true, 10f, 2f)
                close()
                moveToRelative(3.36f, 5.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, -0.06f)
                lineToRelative(-0.07f, 0.06f)
                lineTo(9f, 11.3f)
                lineTo(7.35f, 9.65f)
                lineToRelative(-0.07f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.07f, 0.07f)
                lineToRelative(2f, 2f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.17f, 0.11f, 0.4f, 0.11f, 0.56f, 0f)
                lineToRelative(0.07f, -0.06f)
                lineToRelative(4f, -4f)
                lineToRelative(0.07f, -0.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.06f, -0.63f)
                close()
                moveTo(15.5f, 10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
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
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(-0.65f, 6.37f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.3f, -0.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.3f, 0.74f)
                close()
                moveTo(15.5f, 11f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
            }
        }.build()
        return _CheckmarkLock20!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkLock20: ImageVector? = null
