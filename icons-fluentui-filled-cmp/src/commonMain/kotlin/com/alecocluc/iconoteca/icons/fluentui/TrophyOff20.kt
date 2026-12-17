package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TrophyOff20: ImageVector
    get() {
        if (_TrophyOff20 != null) {
            return _TrophyOff20!!
        }
        _TrophyOff20 = ImageVector.Builder(
            name = "TrophyOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(3.59f, 4.3f)
                curveToRelative(-0.36f, 0.28f, -0.6f, 0.71f, -0.6f, 1.2f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, 2.62f, 2.97f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 3.9f, 3.5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.27f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-0.5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0.6f, -0.07f, 1.19f, -0.26f, 1.7f, -0.55f)
                lineToRelative(4.94f, 4.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(5.5f, 6.2f)
                verticalLineToRelative(2.72f)
                arcTo(2f, 2f, 0f, false, true, 4f, 7f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.22f, 0.13f, -0.4f, 0.32f, -0.47f)
                lineTo(5.5f, 6.21f)
                close()
                moveToRelative(8.9f, 3.76f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, -0.7f, 1.6f)
                lineTo(5.57f, 3.46f)
                arcTo(2f, 2f, 0f, false, true, 7.5f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                horizontalLineToRelative(1f)
                curveToRelative(0.82f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, -2.6f, 2.97f)
                close()
                moveToRelative(0.1f, -1.03f)
                arcTo(2f, 2f, 0f, false, false, 16f, 7f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(3.94f)
                close()
            }
        }.build()
        return _TrophyOff20!!
    }

@Suppress("ObjectPropertyName")
private var _TrophyOff20: ImageVector? = null
