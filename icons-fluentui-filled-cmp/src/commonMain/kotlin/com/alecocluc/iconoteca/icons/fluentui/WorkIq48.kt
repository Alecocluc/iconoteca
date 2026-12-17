package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WorkIq48: ImageVector
    get() {
        if (_WorkIq48 != null) {
            return _WorkIq48!!
        }
        _WorkIq48 = ImageVector.Builder(
            name = "WorkIq48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 6f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                arcToRelative(12.5f, 12.5f, 0f, false, true, -7.5f, 11.46f)
                verticalLineTo(28.5f)
                arcTo(7.5f, 7.5f, 0f, true, false, 29f, 36f)
                horizontalLineToRelative(1.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(29f)
                arcToRelative(5f, 5f, 0f, true, true, 5f, -5f)
                verticalLineTo(39f)
                curveToRelative(0f, 0.17f, 0.03f, 0.33f, 0.1f, 0.48f)
                arcTo(5f, 5f, 0f, false, false, 39f, 43.5f)
                horizontalLineToRelative(1.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(39f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -7.5f, -7.5f)
                horizontalLineTo(29f)
                arcToRelative(9.96f, 9.96f, 0f, false, true, -6.61f, -2.5f)
                horizontalLineTo(13f)
                arcToRelative(9f, 9f, 0f, false, true, -9f, -9f)
                verticalLineToRelative(-1f)
                arcTo(20f, 20f, 0f, false, true, 24f, 6f)
                close()
            }
        }.build()
        return _WorkIq48!!
    }

@Suppress("ObjectPropertyName")
private var _WorkIq48: ImageVector? = null
