package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextBulletListLtr9020: ImageVector
    get() {
        if (_TextBulletListLtr9020 != null) {
            return _TextBulletListLtr9020!!
        }
        _TextBulletListLtr9020 = ImageVector.Builder(
            name = "TextBulletListLtr9020",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, 0f)
                close()
                moveTo(15.25f, 7f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(11f, 7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-9.5f)
                close()
                moveToRelative(-5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-9.5f)
                close()
                moveToRelative(4.25f, -3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                close()
                moveTo(4f, 3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, 0f)
                close()
            }
        }.build()
        return _TextBulletListLtr9020!!
    }

@Suppress("ObjectPropertyName")
private var _TextBulletListLtr9020: ImageVector? = null
