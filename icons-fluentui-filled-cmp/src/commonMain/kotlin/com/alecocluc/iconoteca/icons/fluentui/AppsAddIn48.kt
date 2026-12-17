package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AppsAddIn48: ImageVector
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
                moveTo(36f, 4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4.75f)
                horizontalLineToRelative(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-5.25f)
                horizontalLineToRelative(-5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(5f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveTo(6f, 10.25f)
                curveTo(6f, 7.9f, 7.9f, 6f, 10.25f, 6f)
                horizontalLineToRelative(11f)
                curveToRelative(2.35f, 0f, 4.25f, 1.9f, 4.25f, 4.25f)
                verticalLineTo(22.5f)
                horizontalLineToRelative(12.25f)
                curveToRelative(2.35f, 0f, 4.25f, 1.9f, 4.25f, 4.25f)
                verticalLineToRelative(11f)
                curveTo(42f, 40.1f, 40.1f, 42f, 37.75f, 42f)
                horizontalLineToRelative(-27.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 6f, 37.75f)
                verticalLineToRelative(-27.5f)
                close()
                moveTo(22.5f, 22.5f)
                verticalLineTo(10.25f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-11f)
                curveTo(9.56f, 9f, 9f, 9.56f, 9f, 10.25f)
                verticalLineTo(22.5f)
                horizontalLineToRelative(13.5f)
                close()
                moveTo(9f, 25.5f)
                verticalLineToRelative(12.25f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineTo(22.5f)
                verticalLineTo(25.5f)
                horizontalLineTo(9f)
                close()
                moveTo(25.5f, 39f)
                horizontalLineToRelative(12.25f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-11f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(25.5f)
                verticalLineTo(39f)
                close()
            }
        }.build()
        return _AppsAddIn48!!
    }

@Suppress("ObjectPropertyName")
private var _AppsAddIn48: ImageVector? = null
