package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentRibbon48: ImageVector
    get() {
        if (_DocumentRibbon48 != null) {
            return _DocumentRibbon48!!
        }
        _DocumentRibbon48 = ImageVector.Builder(
            name = "DocumentRibbon48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 4f)
                arcTo(4.25f, 4.25f, 0f, false, false, 8f, 8.25f)
                verticalLineToRelative(13.42f)
                arcToRelative(9.44f, 9.44f, 0f, false, true, 2.5f, -0.62f)
                verticalLineTo(8.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineTo(24f)
                verticalLineToRelative(8.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 27.75f, 19f)
                horizontalLineToRelative(9.75f)
                verticalLineToRelative(20.75f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(19f)
                verticalLineTo(44f)
                horizontalLineToRelative(16.75f)
                curveTo(38.1f, 44f, 40f, 42.1f, 40f, 39.75f)
                verticalLineTo(18.41f)
                curveToRelative(0f, -0.6f, -0.24f, -1.16f, -0.66f, -1.59f)
                lineTo(27.18f, 4.66f)
                curveToRelative(-0.43f, -0.42f, -1f, -0.66f, -1.6f, -0.66f)
                horizontalLineTo(12.26f)
                close()
                moveToRelative(23.23f, 12.5f)
                horizontalLineToRelative(-7.73f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(7.52f)
                lineToRelative(8.98f, 8.98f)
                close()
                moveTo(10.5f, 23.07f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 2f, 14.86f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -2f, -14.86f)
                close()
                moveTo(7.65f, 45.8f)
                curveToRelative(-0.69f, 0.5f, -1.65f, 0f, -1.65f, -0.84f)
                verticalLineToRelative(-6.71f)
                arcToRelative(9.48f, 9.48f, 0f, false, false, 11f, 0f)
                verticalLineToRelative(6.7f)
                curveToRelative(0f, 0.86f, -0.96f, 1.35f, -1.65f, 0.85f)
                lineTo(11.5f, 43f)
                lineToRelative(-3.85f, 2.8f)
                close()
            }
        }.build()
        return _DocumentRibbon48!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentRibbon48: ImageVector? = null
