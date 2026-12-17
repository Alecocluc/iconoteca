package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AppsAddIn48: ImageVector
    get() {
        if (_AppsAddIn48 != null) {
            return _AppsAddIn48!!
        }
        _AppsAddIn48 = ImageVector.Builder(
            name = "AppsAddIn48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(35.75f, 4.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(11f)
                horizontalLineToRelative(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(37f)
                verticalLineToRelative(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(13.5f)
                horizontalLineToRelative(-5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(5.25f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
                moveTo(6f, 10.25f)
                curveTo(6f, 7.9f, 7.9f, 6f, 10.25f, 6f)
                horizontalLineTo(21f)
                curveToRelative(2.35f, 0f, 4.25f, 1.9f, 4.25f, 4.25f)
                verticalLineToRelative(12.5f)
                horizontalLineToRelative(12.5f)
                curveToRelative(2.35f, 0f, 4.25f, 1.9f, 4.25f, 4.25f)
                verticalLineToRelative(10.75f)
                curveTo(42f, 40.1f, 40.1f, 42f, 37.75f, 42f)
                horizontalLineToRelative(-27.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 6f, 37.75f)
                verticalLineToRelative(-27.5f)
                close()
                moveToRelative(16.75f, 12.5f)
                verticalLineToRelative(-12.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(10.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(12.5f)
                horizontalLineToRelative(14.25f)
                close()
                moveTo(8.5f, 25.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(12.5f)
                verticalLineTo(25.25f)
                horizontalLineTo(8.5f)
                close()
                moveTo(25.25f, 39.5f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(27f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-12.5f)
                verticalLineTo(39.5f)
                close()
            }
        }.build()
        return _AppsAddIn48!!
    }

@Suppress("ObjectPropertyName")
private var _AppsAddIn48: ImageVector? = null
