package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextBulletListAdd20: ImageVector
    get() {
        if (_TextBulletListAdd20 != null) {
            return _TextBulletListAdd20!!
        }
        _TextBulletListAdd20 = ImageVector.Builder(
            name = "TextBulletListAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.25f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveTo(7f, 4.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-9.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7f, 4.75f)
                close()
                moveTo(7.75f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(5.46f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, 4.39f, -0.09f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.35f, -1.41f)
                horizontalLineToRelative(-9.5f)
                close()
                moveToRelative(0f, 5f)
                horizontalLineToRelative(2.46f)
                curveToRelative(-0.14f, 0.48f, -0.21f, 0.98f, -0.21f, 1.5f)
                horizontalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(4.5f, 9.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(3.25f, 16f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveTo(20f, 15.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(15f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(16f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(16f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _TextBulletListAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _TextBulletListAdd20: ImageVector? = null
