package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderMultiple32: ImageVector
    get() {
        if (_FolderMultiple32 != null) {
            return _FolderMultiple32!!
        }
        _FolderMultiple32 = ImageVector.Builder(
            name = "FolderMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27.99f, 10.25f)
                curveToRelative(1.21f, 0.8f, 2f, 2.19f, 2f, 3.75f)
                verticalLineToRelative(6f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(10f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.74f, -2f)
                horizontalLineTo(22f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineToRelative(-9.5f)
                lineToRelative(-0.01f, -0.25f)
                close()
                moveTo(22f, 6f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineTo(20f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 20f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(7.96f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2.48f, -1.03f)
                lineToRelative(3.77f, -3.76f)
                arcToRelative(1f, 1f, 0f, false, false, 0.15f, -0.21f)
                horizontalLineTo(22f)
                close()
                moveTo(9.96f, 3f)
                curveToRelative(0.93f, 0f, 1.82f, 0.37f, 2.48f, 1.03f)
                lineTo(14f, 5.59f)
                lineToRelative(-2.97f, 2.97f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9.96f, 9f)
                horizontalLineTo(2f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 3f)
                horizontalLineToRelative(3.46f)
                close()
            }
        }.build()
        return _FolderMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _FolderMultiple32: ImageVector? = null
