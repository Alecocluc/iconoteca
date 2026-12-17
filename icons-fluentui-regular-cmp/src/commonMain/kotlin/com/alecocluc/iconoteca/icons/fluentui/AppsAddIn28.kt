package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AppsAddIn28: ImageVector
    get() {
        if (_AppsAddIn28 != null) {
            return _AppsAddIn28!!
        }
        _AppsAddIn28 = ImageVector.Builder(
            name = "AppsAddIn28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.25f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(6f)
                horizontalLineToRelative(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(22f)
                verticalLineToRelative(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(-3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.25f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(5.75f, 3f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3f, 5.75f)
                verticalLineToRelative(16.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 5.75f, 25f)
                horizontalLineToRelative(16.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 25f, 22.25f)
                verticalLineTo(16f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, -2.75f)
                horizontalLineToRelative(-7.5f)
                verticalLineToRelative(-7.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 12f, 3f)
                horizontalLineTo(5.75f)
                close()
                moveToRelative(7.5f, 10.25f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineTo(12f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(7.5f)
                close()
                moveToRelative(1.5f, 10.25f)
                verticalLineToRelative(-8.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(6.25f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(-1.5f, 0f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-7.5f)
                horizontalLineToRelative(8.75f)
                verticalLineToRelative(8.75f)
                close()
            }
        }.build()
        return _AppsAddIn28!!
    }

@Suppress("ObjectPropertyName")
private var _AppsAddIn28: ImageVector? = null
