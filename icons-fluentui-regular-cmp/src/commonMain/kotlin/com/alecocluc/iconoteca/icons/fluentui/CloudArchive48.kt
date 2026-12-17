package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudArchive48: ImageVector
    get() {
        if (_CloudArchive48 != null) {
            return _CloudArchive48!!
        }
        _CloudArchive48 = ImageVector.Builder(
            name = "CloudArchive48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 9.5f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, -9.5f, 9.72f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.25f, 1.28f)
                horizontalLineTo(11.5f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(24f)
                verticalLineTo(35f)
                horizontalLineTo(11.5f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 0f, -17f)
                horizontalLineToRelative(0.54f)
                arcToRelative(12f, 12f, 0f, false, true, 23.92f, 0f)
                horizontalLineToRelative(0.54f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 7.75f, 5f)
                horizontalLineToRelative(-2.88f)
                arcToRelative(6f, 6f, 0f, false, false, -4.87f, -2.5f)
                horizontalLineToRelative(-1.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.25f, -1.28f)
                verticalLineTo(19f)
                arcTo(9.5f, 9.5f, 0f, false, false, 24f, 9.5f)
                close()
                moveTo(25f, 25f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(20f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(25f)
                close()
                moveToRelative(1f, 7f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(9f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(30f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(12f, 3f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                close()
            }
        }.build()
        return _CloudArchive48!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArchive48: ImageVector? = null
