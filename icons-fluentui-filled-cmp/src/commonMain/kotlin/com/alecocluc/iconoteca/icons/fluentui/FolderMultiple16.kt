package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderMultiple16: ImageVector
    get() {
        if (_FolderMultiple16 != null) {
            return _FolderMultiple16!!
        }
        _FolderMultiple16 = ImageVector.Builder(
            name = "FolderMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.15f, 2.44f)
                lineToRelative(0.85f, 0.85f)
                lineToRelative(-1.56f, 1.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                horizontalLineTo(1f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 2f)
                horizontalLineToRelative(1.59f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                close()
                moveTo(1f, 9.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(4.09f)
                curveToRelative(0.4f, 0f, 0.78f, -0.16f, 1.06f, -0.44f)
                lineTo(8.2f, 3.5f)
                horizontalLineToRelative(2.29f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13f, 6f)
                verticalLineToRelative(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 9.5f)
                close()
                moveTo(14f, 6f)
                verticalLineToRelative(3.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-7f)
                curveToRelative(0.46f, 0.6f, 1.18f, 1f, 2f, 1f)
                horizontalLineToRelative(5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 15f, 9.5f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.82f, -0.4f, -1.54f, -1f, -2f)
                close()
            }
        }.build()
        return _FolderMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _FolderMultiple16: ImageVector? = null
