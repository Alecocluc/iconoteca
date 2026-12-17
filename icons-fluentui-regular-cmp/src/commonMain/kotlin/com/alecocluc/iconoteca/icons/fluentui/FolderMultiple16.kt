package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderMultiple16: ImageVector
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
                moveTo(3.5f, 3f)
                curveTo(2.67f, 3f, 2f, 3.67f, 2f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(3.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                lineTo(6.29f, 4f)
                lineToRelative(-0.85f, -0.85f)
                arcTo(0.5f, 0.5f, 0f, false, false, 5.09f, 3f)
                horizontalLineTo(3.5f)
                close()
                moveTo(1f, 4.44f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 2f)
                horizontalLineToRelative(1.59f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                lineTo(7.2f, 3.5f)
                horizontalLineToRelative(3.29f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13f, 6f)
                verticalLineToRelative(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 9.5f)
                verticalLineTo(4.44f)
                close()
                moveToRelative(6.2f, 0.06f)
                lineTo(6.16f, 5.56f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.09f, 6f)
                horizontalLineTo(2f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(7.2f)
                close()
                moveTo(14f, 6f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                verticalLineToRelative(1.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                horizontalLineToRelative(7f)
                arcTo(3.5f, 3.5f, 0f, false, false, 14f, 9.5f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _FolderMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _FolderMultiple16: ImageVector? = null
