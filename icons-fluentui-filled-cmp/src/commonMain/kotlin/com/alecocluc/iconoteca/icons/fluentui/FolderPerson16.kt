package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderPerson16: ImageVector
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
                moveTo(3.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 4.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(4.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                lineTo(8f, 3.8f)
                lineTo(6.65f, 2.44f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5.59f, 2f)
                horizontalLineTo(3.5f)
                close()
                moveTo(1f, 11.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(4.59f)
                curveToRelative(0.4f, 0f, 0.78f, -0.16f, 1.06f, -0.44f)
                lineTo(9.2f, 4f)
                horizontalLineToRelative(3.29f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 6.5f)
                verticalLineToRelative(0.84f)
                arcToRelative(3f, 3f, 0f, true, false, -4.73f, 3.67f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8.04f, 14f)
                horizontalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 11.5f)
                close()
                moveTo(14.5f, 9f)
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
