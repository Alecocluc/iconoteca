package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudArchive28: ImageVector
    get() {
        if (_CloudArchive28 != null) {
            return _CloudArchive28!!
        }
        _CloudArchive28 = ImageVector.Builder(
            name = "CloudArchive28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 4f)
                arcToRelative(7f, 7f, 0f, false, false, -6.93f, 6.02f)
                arcTo(5.5f, 5.5f, 0f, false, false, 7.5f, 21f)
                horizontalLineTo(14f)
                verticalLineToRelative(-3.27f)
                arcTo(2f, 2f, 0f, false, true, 13f, 16f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10.4f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -4.47f, -2.98f)
                arcTo(7f, 7f, 0f, false, false, 14f, 4f)
                close()
                moveToRelative(1f, 10f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(11f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(15f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(7.5f, 2f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
            }
        }.build()
        return _CloudArchive28!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArchive28: ImageVector? = null
