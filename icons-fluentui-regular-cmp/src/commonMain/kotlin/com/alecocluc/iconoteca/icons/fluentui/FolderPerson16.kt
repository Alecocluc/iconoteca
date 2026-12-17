package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderPerson16: ImageVector
    get() {
        if (_FolderPerson16 != null) {
            return _FolderPerson16!!
        }
        _FolderPerson16 = ImageVector.Builder(
            name = "FolderPerson16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6f)
                verticalLineTo(4.5f)
                curveTo(2f, 3.67f, 2.67f, 3f, 3.5f, 3f)
                horizontalLineToRelative(2.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.15f)
                lineTo(7.29f, 4.5f)
                lineTo(5.94f, 5.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                horizontalLineTo(2f)
                close()
                moveToRelative(1.5f, -4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 14f)
                horizontalLineToRelative(4.54f)
                arcToRelative(3.29f, 3.29f, 0f, false, true, 0.01f, -1f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(3.59f)
                curveToRelative(0.4f, 0f, 0.78f, -0.16f, 1.06f, -0.44f)
                lineTo(8.2f, 5f)
                horizontalLineToRelative(4.29f)
                curveToRelative(0.8f, 0f, 1.44f, 0.62f, 1.5f, 1.4f)
                curveToRelative(0.4f, 0.23f, 0.74f, 0.55f, 1f, 0.94f)
                verticalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 4f)
                horizontalLineTo(8.2f)
                lineTo(6.66f, 2.44f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5.59f, 2f)
                horizontalLineTo(3.5f)
                close()
                moveToRelative(11f, 7f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(9f, 14.75f, 9f, 13.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _FolderPerson16!!
    }

@Suppress("ObjectPropertyName")
private var _FolderPerson16: ImageVector? = null
