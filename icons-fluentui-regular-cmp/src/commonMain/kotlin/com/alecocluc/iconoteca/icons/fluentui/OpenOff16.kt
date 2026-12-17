package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.OpenOff16: ImageVector
    get() {
        if (_OpenOff16 != null) {
            return _OpenOff16!!
        }
        _OpenOff16 = ImageVector.Builder(
            name = "OpenOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.88f, 13.59f)
                lineToRelative(1.27f, 1.26f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(2.4f, 3.12f)
                curveTo(2.15f, 3.52f, 2f, 4f, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                curveToRelative(0.5f, 0f, 0.98f, -0.15f, 1.38f, -0.41f)
                close()
                moveToRelative(-0.73f, -0.74f)
                curveToRelative(-0.2f, 0.1f, -0.42f, 0.15f, -0.65f, 0.15f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.23f, 0.05f, -0.45f, 0.15f, -0.65f)
                lineToRelative(9f, 9f)
                close()
                moveToRelative(-3.37f, -6.2f)
                lineToRelative(0.57f, 0.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.27f, -0.14f)
                lineTo(13f, 3.71f)
                verticalLineToRelative(3.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(9.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.02f)
                lineTo(8.92f, 6.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.14f, 0.27f)
                close()
                moveToRelative(5.2f, 5.2f)
                lineToRelative(-0.98f, -0.97f)
                verticalLineTo(9.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2.23f)
                curveToRelative(0f, 0.12f, 0f, 0.24f, -0.02f, 0.35f)
                close()
                moveTo(4.15f, 2.02f)
                lineToRelative(0.97f, 0.98f)
                horizontalLineToRelative(1.61f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(4.5f)
                curveToRelative(-0.12f, 0f, -0.24f, 0f, -0.35f, 0.02f)
                close()
            }
        }.build()
        return _OpenOff16!!
    }

@Suppress("ObjectPropertyName")
private var _OpenOff16: ImageVector? = null
