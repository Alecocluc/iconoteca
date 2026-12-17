package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderMail16: ImageVector
    get() {
        if (_FolderMail16 != null) {
            return _FolderMail16!!
        }
        _FolderMail16 = ImageVector.Builder(
            name = "FolderMail16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(3.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                lineTo(7.29f, 4.5f)
                lineTo(5.94f, 3.15f)
                arcTo(0.5f, 0.5f, 0f, false, false, 5.59f, 3f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 3f, 2f, 3.67f, 2f, 4.5f)
                close()
                moveToRelative(-1f, 0f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 2f)
                horizontalLineToRelative(2.09f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                lineTo(8.2f, 4f)
                horizontalLineToRelative(4.29f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 6.5f)
                verticalLineToRelative(0.55f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, -0.5f, -0.05f)
                horizontalLineTo(14f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(8.2f)
                lineTo(6.66f, 6.56f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.59f, 7f)
                horizontalLineTo(2f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.17f, 0.02f, 0.34f, 0.05f, 0.5f)
                horizontalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(10.51f, 7.43f)
                lineTo(7.01f, 9.3f)
                curveToRelative(0.1f, -0.73f, 0.73f, -1.3f, 1.49f, -1.3f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                lineToRelative(-4.49f, 2.43f)
                close()
                moveToRelative(0.23f, 1.01f)
                lineToRelative(4.26f, -2.3f)
                verticalLineToRelative(2.86f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7f, 13.5f)
                verticalLineToRelative(-3.05f)
                lineToRelative(4.25f, 2.48f)
                curveToRelative(0.15f, 0.09f, 0.33f, 0.1f, 0.49f, 0.01f)
                close()
            }
        }.build()
        return _FolderMail16!!
    }

@Suppress("ObjectPropertyName")
private var _FolderMail16: ImageVector? = null
