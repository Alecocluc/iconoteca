package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderOpenVertical16: ImageVector
    get() {
        if (_FolderOpenVertical16 != null) {
            return _FolderOpenVertical16!!
        }
        _FolderOpenVertical16 = ImageVector.Builder(
            name = "FolderOpenVertical16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 2f)
                horizontalLineTo(6.9f)
                lineToRelative(1.6f, 0.92f)
                arcToRelative(3f, 3f, 0f, false, true, 1.5f, 2.6f)
                verticalLineToRelative(6.4f)
                curveToRelative(0.58f, -0.21f, 1f, -0.77f, 1f, -1.42f)
                verticalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.35f)
                lineToRelative(1.7f, -1.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, -0.35f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveTo(2f, 7.07f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2f, 7f)
                verticalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 1f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 3.5f)
                verticalLineToRelative(1.09f)
                curveToRelative(0f, 0.4f, -0.16f, 0.78f, -0.44f, 1.06f)
                lineTo(12f, 7.2f)
                verticalLineToRelative(3.29f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.04f, 2.46f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.71f, 1.7f)
                lineTo(3.5f, 13.08f)
                arcToRelative(3f, 3f, 0f, false, true, -1.5f, -2.6f)
                verticalLineTo(7.07f)
                close()
                moveToRelative(7f, -1.55f)
                arcTo(2f, 2f, 0f, false, false, 8f, 3.8f)
                lineTo(5.25f, 2.2f)
                arcTo(1.5f, 1.5f, 0f, false, false, 3f, 3.5f)
                verticalLineToRelative(6.98f)
                arcToRelative(2f, 2f, 0f, false, false, 1f, 1.73f)
                lineToRelative(2.75f, 1.59f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9f, 12.5f)
                verticalLineTo(5.52f)
                close()
            }
        }.build()
        return _FolderOpenVertical16!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpenVertical16: ImageVector? = null
