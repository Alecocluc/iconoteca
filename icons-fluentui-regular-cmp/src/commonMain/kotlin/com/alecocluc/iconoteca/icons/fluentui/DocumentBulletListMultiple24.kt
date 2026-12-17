package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentBulletListMultiple24: ImageVector
    get() {
        if (_DocumentBulletListMultiple24 != null) {
            return _DocumentBulletListMultiple24!!
        }
        _DocumentBulletListMultiple24 = ImageVector.Builder(
            name = "DocumentBulletListMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 11.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveTo(7f, 15.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                close()
                moveToRelative(3f, -3f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(0.75f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.05f)
                close()
                moveTo(6.25f, 2f)
                curveTo(5.01f, 2f, 4f, 3f, 4f, 4.25f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(9f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(8.87f)
                curveToRelative(0f, -0.6f, -0.24f, -1.17f, -0.66f, -1.6f)
                lineToRelative(-4.62f, -4.61f)
                curveToRelative(-0.42f, -0.42f, -1f, -0.66f, -1.59f, -0.66f)
                horizontalLineTo(6.25f)
                close()
                moveTo(5.5f, 4.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(4.25f)
                verticalLineToRelative(3.25f)
                curveTo(10.5f, 7.99f, 11.51f, 9f, 12.75f, 9f)
                horizontalLineTo(16f)
                verticalLineToRelative(8.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-13f)
                close()
                moveToRelative(6.5f, 2.5f)
                verticalLineTo(4.56f)
                lineToRelative(2.94f, 2.94f)
                horizontalLineToRelative(-2.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(8.75f, 22f)
                curveToRelative(-0.98f, 0f, -1.81f, -0.63f, -2.12f, -1.5f)
                horizontalLineToRelative(8.62f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(8.94f)
                lineToRelative(0.84f, 0.84f)
                curveToRelative(0.42f, 0.42f, 0.66f, 1f, 0.66f, 1.59f)
                verticalLineToRelative(5.88f)
                arcTo(4.75f, 4.75f, 0f, false, true, 15.25f, 22f)
                horizontalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _DocumentBulletListMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentBulletListMultiple24: ImageVector? = null
