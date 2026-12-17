package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonAdd48: ImageVector
    get() {
        if (_PersonAdd48 != null) {
            return _PersonAdd48!!
        }
        _PersonAdd48 = ImageVector.Builder(
            name = "PersonAdd48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 4f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveToRelative(-7.5f, 10f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -15f, 0f)
                close()
                moveToRelative(-4.25f, 14f)
                arcTo(4.25f, 4.25f, 0f, false, false, 6f, 32.25f)
                verticalLineTo(33f)
                curveToRelative(0f, 3.76f, 1.94f, 6.57f, 4.92f, 8.38f)
                curveTo(13.85f, 43.16f, 17.79f, 44f, 22f, 44f)
                curveToRelative(1.17f, 0f, 2.32f, -0.06f, 3.43f, -0.2f)
                curveToRelative(-0.65f, -0.71f, -1.23f, -1.5f, -1.72f, -2.35f)
                curveToRelative(-0.56f, 0.03f, -1.13f, 0.05f, -1.71f, 0.05f)
                curveToRelative(-3.93f, 0f, -7.37f, -0.79f, -9.78f, -2.26f)
                curveTo(9.86f, 37.81f, 8.5f, 35.74f, 8.5f, 33f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineTo(22.8f)
                curveToRelative(0.33f, -0.88f, 0.74f, -1.72f, 1.24f, -2.5f)
                horizontalLineTo(10.25f)
                close()
                moveTo(46f, 35f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-10f, -7f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _PersonAdd48!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAdd48: ImageVector? = null
