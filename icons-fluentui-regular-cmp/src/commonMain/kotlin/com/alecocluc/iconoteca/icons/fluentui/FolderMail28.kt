package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderMail28: ImageVector
    get() {
        if (_FolderMail28 != null) {
            return _FolderMail28!!
        }
        _FolderMail28 = ImageVector.Builder(
            name = "FolderMail28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 6.68f)
                verticalLineTo(9f)
                horizontalLineToRelative(5.92f)
                curveToRelative(0.33f, 0f, 0.65f, -0.13f, 0.89f, -0.37f)
                lineToRelative(1.88f, -1.88f)
                lineToRelative(-1.88f, -1.88f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.89f, -0.37f)
                horizontalLineTo(5.75f)
                curveToRelative(-1.22f, 0f, -2.21f, 0.97f, -2.25f, 2.18f)
                close()
                moveTo(2f, 9.83f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(3.67f)
                curveToRelative(0.73f, 0f, 1.43f, 0.29f, 1.95f, 0.8f)
                lineToRelative(2.2f, 2.2f)
                horizontalLineToRelative(8.68f)
                arcTo(3.75f, 3.75f, 0f, false, true, 26f, 9.75f)
                verticalLineToRelative(3.59f)
                arcToRelative(3.49f, 3.49f, 0f, false, false, -1.5f, -0.34f)
                verticalLineTo(9.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-8.69f)
                lineToRelative(-2.2f, 2.2f)
                curveToRelative(-0.51f, 0.51f, -1.2f, 0.8f, -1.94f, 0.8f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(9.75f)
                curveToRelative(0f, 1.24f, 1.01f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(13f)
                curveToRelative(0f, 0.54f, 0.12f, 1.05f, 0.34f, 1.5f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 20.25f)
                verticalLineTo(9.83f)
                close()
                moveTo(16.5f, 14f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineToRelative(0.2f)
                lineToRelative(6.5f, 3.24f)
                lineTo(27f, 16.7f)
                verticalLineToRelative(-0.19f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(27f, 17.8f)
                lineToRelative(-6.28f, 3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.44f, 0f)
                lineTo(14f, 17.8f)
                verticalLineToRelative(4.69f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-4.7f)
                close()
            }
        }.build()
        return _FolderMail28!!
    }

@Suppress("ObjectPropertyName")
private var _FolderMail28: ImageVector? = null
