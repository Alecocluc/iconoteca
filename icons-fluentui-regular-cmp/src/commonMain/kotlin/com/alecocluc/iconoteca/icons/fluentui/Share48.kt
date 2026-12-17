package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Share48: ImageVector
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
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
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
                curveToRelative(0.44f, -0.2f, 0.96f, -0.14f, 1.34f, 0.17f)
                lineToRelative(14.5f, 12.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.03f, 1.88f)
                lineTo(31.1f, 29.67f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.09f, -0.92f)
                verticalLineToRelative(-5.72f)
                curveToRelative(-2.05f, 0.1f, -4.02f, 0.47f, -6.04f, 1.47f)
                curveToRelative(-2.28f, 1.12f, -4.71f, 3.09f, -7.42f, 6.54f)
                lineToRelative(-0.54f, 0.71f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.25f, -0.67f)
                curveToRelative(-0.26f, -3.99f, 0.8f, -9.44f, 3.53f, -13.92f)
                curveToRelative(2.58f, -4.24f, 6.74f, -7.7f, 12.72f, -8.12f)
                verticalLineTo(3.25f)
                curveToRelative(0f, -0.49f, 0.28f, -0.93f, 0.72f, -1.13f)
                close()
                moveToRelative(1.78f, 8.13f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.25f, 1.25f)
                curveToRelative(-5.59f, 0f, -9.41f, 3f, -11.84f, 6.96f)
                arcToRelative(22.89f, 22.89f, 0f, false, false, -3.04f, 8.9f)
                arcToRelative(22.02f, 22.02f, 0f, false, true, 6.48f, -5.1f)
                arcToRelative(18.19f, 18.19f, 0f, false, true, 8.4f, -1.76f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.25f, 1.25f)
                verticalLineToRelative(4.16f)
                lineToRelative(11.36f, -10.37f)
                lineToRelative(-11.36f, -9.6f)
                verticalLineToRelative(4.31f)
                close()
            }
        }.build()
        return _Share48!!
    }

@Suppress("ObjectPropertyName")
private var _Share48: ImageVector? = null
