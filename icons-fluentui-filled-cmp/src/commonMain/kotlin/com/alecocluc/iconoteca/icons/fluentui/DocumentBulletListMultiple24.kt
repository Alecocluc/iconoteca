package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentBulletListMultiple24: ImageVector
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
                moveTo(4f, 4.25f)
                curveTo(4f, 3.01f, 5f, 2f, 6.25f, 2f)
                horizontalLineToRelative(4.25f)
                verticalLineToRelative(4.75f)
                curveTo(10.5f, 7.99f, 11.51f, 9f, 12.75f, 9f)
                horizontalLineToRelative(4.75f)
                verticalLineToRelative(8.25f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-9f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-13f)
                close()
                moveToRelative(3.75f, 7.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveTo(7f, 15.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                close()
                moveToRelative(3f, -3f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
                moveToRelative(0.75f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.05f)
                close()
                moveTo(12f, 6.75f)
                verticalLineTo(2.47f)
                lineToRelative(0.22f, 0.19f)
                lineToRelative(4.62f, 4.62f)
                lineToRelative(0.2f, 0.22f)
                horizontalLineToRelative(-4.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(6.63f, 20.5f)
                curveToRelative(0.3f, 0.87f, 1.14f, 1.5f, 2.12f, 1.5f)
                horizontalLineToRelative(6.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 20f, 17.25f)
                verticalLineToRelative(-5.88f)
                curveToRelative(0f, -0.6f, -0.24f, -1.17f, -0.66f, -1.6f)
                lineToRelative(-0.84f, -0.83f)
                verticalLineToRelative(8.31f)
                curveToRelative(0f, 1.8f, -1.45f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.63f)
                close()
            }
        }.build()
        return _DocumentBulletListMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentBulletListMultiple24: ImageVector? = null
