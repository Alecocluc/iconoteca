package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextBulletListAdd24: ImageVector
    get() {
        if (_TextBulletListAdd24 != null) {
            return _TextBulletListAdd24!!
        }
        _TextBulletListAdd24 = ImageVector.Builder(
            name = "TextBulletListAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 18f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                close()
                moveToRelative(7.02f, -1f)
                horizontalLineTo(7.38f)
                arcToRelative(1f, 1f, 0f, false, false, 0.12f, 2f)
                horizontalLineToRelative(4.67f)
                arcToRelative(6.52f, 6.52f, 0f, false, true, -0.15f, -2f)
                close()
                moveToRelative(1.79f, -4f)
                horizontalLineTo(7.5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(18.5f)
                curveToRelative(-1.84f, 0f, -3.5f, 0.77f, -4.69f, 2f)
                close()
                moveTo(5f, 12f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                close()
                moveToRelative(0f, -6f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                close()
                moveToRelative(16f, -1f)
                horizontalLineTo(7.38f)
                arcToRelative(1f, 1f, 0f, false, false, 0.12f, 2f)
                horizontalLineToRelative(13.62f)
                arcTo(1f, 1f, 0f, false, false, 21f, 5f)
                close()
                moveToRelative(3f, 12.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveToRelative(-5f, 0.5f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(19f)
                close()
            }
        }.build()
        return _TextBulletListAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _TextBulletListAdd24: ImageVector? = null
