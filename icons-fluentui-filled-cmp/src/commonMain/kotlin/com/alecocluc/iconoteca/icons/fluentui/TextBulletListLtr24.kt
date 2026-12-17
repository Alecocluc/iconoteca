package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextBulletListLtr24: ImageVector
    get() {
        if (_TextBulletListLtr24 != null) {
            return _TextBulletListLtr24!!
        }
        _TextBulletListLtr24 = ImageVector.Builder(
            name = "TextBulletListLtr24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 16.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(4f, 0.5f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(7.5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(21f)
                horizontalLineTo(7.5f)
                close()
                moveToRelative(-4f, -6.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(4f, 0.5f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(7.5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(21f)
                horizontalLineTo(7.5f)
                close()
                moveToRelative(-4f, -6.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(4f, 0.5f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, 0.12f, 2f)
                horizontalLineTo(7.5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(21f)
                horizontalLineTo(7.5f)
                close()
            }
        }.build()
        return _TextBulletListLtr24!!
    }

@Suppress("ObjectPropertyName")
private var _TextBulletListLtr24: ImageVector? = null
