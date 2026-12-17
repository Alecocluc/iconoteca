package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ReadingModeMobile24: ImageVector
    get() {
        if (_ReadingModeMobile24 != null) {
            return _ReadingModeMobile24!!
        }
        _ReadingModeMobile24 = ImageVector.Builder(
            name = "ReadingModeMobile24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 2f)
                curveToRelative(1.2f, 0f, 2.17f, 0.93f, 2.24f, 2.1f)
                lineToRelative(0.01f, 0.15f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 1.19f, -0.93f, 2.16f, -2.1f, 2.24f)
                horizontalLineTo(6.25f)
                curveToRelative(-1.2f, 0f, -2.17f, -0.92f, -2.24f, -2.09f)
                lineTo(4f, 19.75f)
                verticalLineTo(4.25f)
                curveToRelative(0f, -1.19f, 0.93f, -2.16f, 2.1f, -2.24f)
                horizontalLineToRelative(11.65f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.38f, 0f, -0.7f, 0.28f, -0.74f, 0.65f)
                lineToRelative(-0.01f, 0.1f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 0.38f, 0.28f, 0.7f, 0.65f, 0.74f)
                horizontalLineToRelative(11.6f)
                curveToRelative(0.38f, 0f, 0.7f, -0.27f, 0.74f, -0.64f)
                lineToRelative(0.01f, -0.1f)
                verticalLineTo(4.25f)
                curveToRelative(0f, -0.38f, -0.28f, -0.7f, -0.65f, -0.74f)
                horizontalLineToRelative(-0.1f)
                close()
                moveToRelative(-5.5f, 9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(4.6f)
                close()
                moveToRelative(4f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-8.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(8.6f)
                close()
                moveToRelative(0f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-8.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(8.6f)
                close()
            }
        }.build()
        return _ReadingModeMobile24!!
    }

@Suppress("ObjectPropertyName")
private var _ReadingModeMobile24: ImageVector? = null
