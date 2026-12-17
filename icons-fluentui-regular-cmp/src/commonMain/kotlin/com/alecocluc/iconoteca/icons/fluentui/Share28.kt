package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Share28: ImageVector
    get() {
        if (_Share28 != null) {
            return _Share28!!
        }
        _Share28 = ImageVector.Builder(
            name = "Share28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                horizontalLineToRelative(-5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.5f, 7.25f)
                verticalLineToRelative(13.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, 2.75f)
                horizontalLineToRelative(13.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, -2.75f)
                verticalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(5f)
                curveTo(25f, 23.1f, 23.1f, 25f, 20.75f, 25f)
                horizontalLineTo(7.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 3f, 20.75f)
                verticalLineTo(7.25f)
                curveTo(3f, 4.9f, 4.9f, 3f, 7.25f, 3f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(5.18f, -0.93f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.8f, 0.1f)
                lineToRelative(8.24f, 6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.04f, 1.13f)
                lineToRelative(-8.25f, 7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.26f, -0.55f)
                verticalLineToRelative(-3.74f)
                arcToRelative(10f, 10f, 0f, false, false, -3.85f, 0.8f)
                curveToRelative(-1.59f, 0.7f, -3.35f, 2.02f, -5.16f, 4.58f)
                lineToRelative(-0.37f, 0.53f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6.25f, 19f)
                curveToRelative(0f, -4.4f, 1.34f, -7.56f, 3.51f, -9.6f)
                arcTo(11.19f, 11.19f, 0f, false, true, 17f, 6.51f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.29f, 0.17f, -0.55f, 0.43f, -0.68f)
                close()
                moveToRelative(1.07f, 5.18f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                curveToRelative(-2.66f, 0f, -5.15f, 0.77f, -6.96f, 2.48f)
                curveToRelative(-1.41f, 1.34f, -2.47f, 3.3f, -2.87f, 6.05f)
                arcToRelative(13f, 13f, 0f, false, true, 4.62f, -3.6f)
                curveToRelative(2f, -0.87f, 3.8f, -0.93f, 5.21f, -0.93f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, 0.75f)
                verticalLineToRelative(2.77f)
                lineToRelative(6.36f, -5.98f)
                lineToRelative(-6.36f, -5.2f)
                verticalLineToRelative(2.91f)
                close()
            }
        }.build()
        return _Share28!!
    }

@Suppress("ObjectPropertyName")
private var _Share28: ImageVector? = null
