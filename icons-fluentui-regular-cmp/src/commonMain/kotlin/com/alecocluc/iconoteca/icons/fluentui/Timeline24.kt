package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Timeline24: ImageVector
    get() {
        if (_Timeline24 != null) {
            return _Timeline24!!
        }
        _Timeline24 = ImageVector.Builder(
            name = "Timeline24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.25f, 13f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 21f, 2f, 20.22f, 2f, 19.25f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(21f, 14.9f)
                verticalLineToRelative(5.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(14.91f)
                arcToRelative(3f, 3f, 0f, false, false, 1.5f, -0.01f)
                close()
                moveToRelative(-5.75f, -0.4f)
                horizontalLineTo(3.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.14f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineToRelative(-4.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                close()
                moveToRelative(5f, -4.4f)
                arcToRelative(1.9f, 1.9f, 0f, true, true, 0f, 3.8f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, 0f, -3.8f)
                close()
                moveToRelative(-5f, -7.1f)
                curveTo(16.2f, 3f, 17f, 3.78f, 17f, 4.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.97f, -0.79f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 11f, 2f, 10.22f, 2f, 9.25f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.92f, 0.7f, -1.67f, 1.6f, -1.74f)
                lineTo(3.75f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineTo(3.69f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.2f, 0.25f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.14f, 0.12f, 0.25f, 0.26f, 0.25f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.13f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineToRelative(-4.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                close()
                moveToRelative(5f, -1.5f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineTo(9.1f)
                arcToRelative(3f, 3f, 0f, false, false, -1.5f, -0.01f)
                verticalLineTo(3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _Timeline24!!
    }

@Suppress("ObjectPropertyName")
private var _Timeline24: ImageVector? = null
