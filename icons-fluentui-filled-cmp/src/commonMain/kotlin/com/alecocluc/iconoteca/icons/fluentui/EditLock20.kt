package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EditLock20: ImageVector
    get() {
        if (_EditLock20 != null) {
            return _EditLock20!!
        }
        _EditLock20 = ImageVector.Builder(
            name = "EditLock20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.92f, 2.87f)
                arcToRelative(2.97f, 2.97f, 0f, false, true, 4.2f, 4.21f)
                lineToRelative(-0.66f, 0.67f)
                lineToRelative(-4.2f, -4.2f)
                lineToRelative(0.66f, -0.68f)
                close()
                moveToRelative(-1.38f, 1.38f)
                lineToRelative(-8f, 8f)
                curveToRelative(-0.32f, 0.33f, -0.55f, 0.74f, -0.65f, 1.2f)
                lineToRelative(-0.88f, 3.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.6f)
                lineToRelative(3.92f, -0.87f)
                curveToRelative(0.47f, -0.1f, 0.9f, -0.34f, 1.24f, -0.68f)
                lineTo(10f, 14.2f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, 1.5f, -1.94f)
                verticalLineTo(11f)
                arcToRelative(3f, 3f, 0f, false, true, 3.95f, -2.85f)
                lineToRelative(-3.9f, -3.9f)
                close()
                moveTo(12.5f, 11f)
                verticalLineToRelative(1f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-0.5f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
                moveToRelative(1f, 1f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(1f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _EditLock20!!
    }

@Suppress("ObjectPropertyName")
private var _EditLock20: ImageVector? = null
