package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Share48: ImageVector
    get() {
        if (_Share48 != null) {
            return _Share48!!
        }
        _Share48 = ImageVector.Builder(
            name = "Share48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.75f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, -4.75f, 4.75f)
                verticalLineToRelative(21.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.75f, 4.75f)
                horizontalLineToRelative(21.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.75f, -4.75f)
                verticalLineToRelative(-6.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 4f, -3.25f, 7.25f, -7.25f, 7.25f)
                horizontalLineToRelative(-21.5f)
                curveTo(9.25f, 42f, 6f, 38.75f, 6f, 34.75f)
                verticalLineToRelative(-21.5f)
                curveTo(6f, 9.25f, 9.25f, 6f, 13.25f, 6f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(8.97f, -3.88f)
                curveToRelative(0.44f, -0.2f, 0.96f, -0.14f, 1.33f, 0.17f)
                lineToRelative(14.5f, 12.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.04f, 1.88f)
                lineTo(31.1f, 29.67f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.1f, -0.92f)
                verticalLineToRelative(-5.72f)
                curveToRelative(-2.05f, 0.1f, -4.01f, 0.47f, -6.03f, 1.47f)
                curveToRelative(-2.28f, 1.12f, -4.72f, 3.09f, -7.42f, 6.54f)
                lineToRelative(-0.54f, 0.71f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.22f, -0.48f)
                lineToRelative(-0.03f, -0.19f)
                curveToRelative(-0.26f, -3.99f, 0.79f, -9.44f, 3.53f, -13.92f)
                curveTo(18.86f, 12.92f, 23f, 9.46f, 29f, 9.04f)
                verticalLineTo(3.25f)
                curveToRelative(0f, -0.49f, 0.28f, -0.93f, 0.72f, -1.13f)
                close()
            }
        }.build()
        return _Share48!!
    }

@Suppress("ObjectPropertyName")
private var _Share48: ImageVector? = null
