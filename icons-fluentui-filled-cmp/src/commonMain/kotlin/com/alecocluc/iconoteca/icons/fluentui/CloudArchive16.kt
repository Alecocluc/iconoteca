package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudArchive16: ImageVector
    get() {
        if (_CloudArchive16 != null) {
            return _CloudArchive16!!
        }
        _CloudArchive16 = ImageVector.Builder(
            name = "CloudArchive16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.03f, 5.5f)
                arcToRelative(4f, 4f, 0f, false, true, 7.94f, 0f)
                curveToRelative(1.06f, 0.08f, 1.98f, 0.66f, 2.52f, 1.5f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, 3.73f)
                verticalLineTo(12f)
                horizontalLineTo(4.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -0.22f, -6.5f)
                close()
                moveTo(8f, 8f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(8f)
                close()
                moveToRelative(7f, 3f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(-5f, 1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _CloudArchive16!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArchive16: ImageVector? = null
