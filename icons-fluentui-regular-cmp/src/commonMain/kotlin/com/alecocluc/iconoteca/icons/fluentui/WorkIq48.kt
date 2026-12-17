package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WorkIq48: ImageVector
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
                verticalLineToRelative(1.04f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, 5f)
                horizontalLineToRelative(1.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(41.5f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -7.5f, -7.5f)
                verticalLineToRelative(-0.25f)
                curveToRelative(-0.8f, 0.16f, -1.64f, 0.25f, -2.5f, 0.25f)
                horizontalLineTo(29f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 7.5f, -7.5f)
                verticalLineToRelative(3.66f)
                arcToRelative(10f, 10f, 0f, false, false, 5f, -8.66f)
                arcToRelative(17.5f, 17.5f, 0f, true, false, -35f, 0f)
                verticalLineToRelative(1f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, 6.5f)
                horizontalLineToRelative(3.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(13f)
                arcToRelative(9f, 9f, 0f, false, true, -9f, -9f)
                verticalLineToRelative(-1f)
                arcTo(20f, 20f, 0f, false, true, 24f, 6f)
                close()
                moveToRelative(5f, 20f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.86f, 0f, 1.7f, -0.11f, 2.5f, -0.32f)
                verticalLineTo(31f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                close()
            }
        }.build()
        return _WorkIq48!!
    }

@Suppress("ObjectPropertyName")
private var _WorkIq48: ImageVector? = null
