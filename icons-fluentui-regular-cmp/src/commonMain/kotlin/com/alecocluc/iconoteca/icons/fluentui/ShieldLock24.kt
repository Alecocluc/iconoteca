package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldLock24: ImageVector
    get() {
        if (_ShieldLock24 != null) {
            return _ShieldLock24!!
        }
        _ShieldLock24 = ImageVector.Builder(
            name = "ShieldLock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                curveToRelative(2.66f, 0f, 5.26f, -0.94f, 7.8f, -2.85f)
                curveToRelative(0.27f, -0.2f, 0.63f, -0.2f, 0.9f, 0f)
                curveTo(14.99f, 4.05f, 17.59f, 5f, 20.25f, 5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(11f)
                lineToRelative(-0.01f, 0.54f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -1.49f, -0.9f)
                verticalLineTo(6.48f)
                arcToRelative(14.36f, 14.36f, 0f, false, true, -7.5f, -2.8f)
                arcToRelative(14.36f, 14.36f, 0f, false, true, -7.5f, 2.8f)
                verticalLineTo(11f)
                curveToRelative(0f, 4.26f, 2.45f, 7.38f, 7.5f, 9.44f)
                arcToRelative(21f, 21f, 0f, false, false, 1f, -0.44f)
                verticalLineToRelative(1.65f)
                lineToRelative(-0.73f, 0.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.54f, 0f)
                curveTo(5.96f, 19.68f, 3f, 16f, 3f, 11f)
                verticalLineTo(5.75f)
                close()
                moveTo(16f, 15f)
                verticalLineToRelative(-1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(0.5f)
                close()
                moveToRelative(1.5f, -1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
                moveToRelative(2f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
            }
        }.build()
        return _ShieldLock24!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldLock24: ImageVector? = null
