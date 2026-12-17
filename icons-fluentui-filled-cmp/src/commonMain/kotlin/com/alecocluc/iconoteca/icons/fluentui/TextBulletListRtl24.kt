package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextBulletListRtl24: ImageVector
    get() {
        if (_TextBulletListRtl24 != null) {
            return _TextBulletListRtl24!!
        }
        _TextBulletListRtl24 = ImageVector.Builder(
            name = "TextBulletListRtl24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 16.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(-4f, 0.5f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.12f, 2f)
                horizontalLineTo(16.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.12f, -2f)
                horizontalLineToRelative(-0.12f)
                close()
                moveToRelative(4f, -6.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(-4f, 0.5f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.12f, 2f)
                horizontalLineTo(16.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.12f, -2f)
                horizontalLineToRelative(-0.12f)
                close()
                moveToRelative(4f, -6.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(-4f, 0.5f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.12f, 2f)
                horizontalLineTo(16.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.12f, -2f)
                horizontalLineToRelative(-0.12f)
                close()
            }
        }.build()
        return _TextBulletListRtl24!!
    }

@Suppress("ObjectPropertyName")
private var _TextBulletListRtl24: ImageVector? = null
