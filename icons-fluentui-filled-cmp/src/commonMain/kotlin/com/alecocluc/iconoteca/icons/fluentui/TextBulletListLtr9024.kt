package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextBulletListLtr9024: ImageVector
    get() {
        if (_TextBulletListLtr9024 != null) {
            return _TextBulletListLtr9024!!
        }
        _TextBulletListLtr9024 = ImageVector.Builder(
            name = "TextBulletListLtr9024",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(-0.5f, 4f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0.12f)
                verticalLineTo(7.5f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, -0.12f)
                verticalLineToRelative(0.12f)
                close()
                moveToRelative(6.5f, -4f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(-0.5f, 4f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0.12f)
                verticalLineTo(7.5f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, -0.12f)
                verticalLineToRelative(0.12f)
                close()
                moveToRelative(6.5f, -4f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(-0.5f, 4f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0.12f)
                verticalLineTo(7.5f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, -0.12f)
                verticalLineToRelative(0.12f)
                close()
            }
        }.build()
        return _TextBulletListLtr9024!!
    }

@Suppress("ObjectPropertyName")
private var _TextBulletListLtr9024: ImageVector? = null
