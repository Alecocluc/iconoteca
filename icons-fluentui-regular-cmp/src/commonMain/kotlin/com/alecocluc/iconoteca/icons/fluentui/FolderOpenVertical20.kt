package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderOpenVertical20: ImageVector
    get() {
        if (_FolderOpenVertical20 != null) {
            return _FolderOpenVertical20!!
        }
        _FolderOpenVertical20 = ImageVector.Builder(
            name = "FolderOpenVertical20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 3f)
                horizontalLineTo(7.9f)
                lineToRelative(2.6f, 1.5f)
                arcTo(3f, 3f, 0f, false, true, 12f, 7.1f)
                verticalLineTo(15f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.35f)
                lineToRelative(1.7f, -1.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, -0.35f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveTo(4.02f, 4.28f)
                lineTo(4f, 4.5f)
                verticalLineToRelative(9.4f)
                arcToRelative(2f, 2f, 0f, false, false, 1f, 1.73f)
                lineToRelative(3.75f, 2.17f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11f, 16.5f)
                verticalLineTo(7.1f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                lineTo(6.25f, 3.2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.23f, 1.08f)
                close()
                moveTo(5.54f, 2f)
                horizontalLineToRelative(8.96f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 4.5f)
                verticalLineToRelative(2.59f)
                curveToRelative(0f, 0.4f, -0.16f, 0.77f, -0.44f, 1.06f)
                lineTo(15f, 9.7f)
                verticalLineToRelative(3.79f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.75f, 2.16f)
                lineTo(4.5f, 16.5f)
                arcTo(3f, 3f, 0f, false, true, 3f, 13.9f)
                verticalLineTo(4.5f)
                arcToRelative(2.54f, 2.54f, 0f, false, true, 0.6f, -1.62f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.54f, 2f)
                close()
            }
        }.build()
        return _FolderOpenVertical20!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpenVertical20: ImageVector? = null
