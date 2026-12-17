package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.FolderMail32: ImageVector
    get() {
        if (_FolderMail32 != null) {
            return _FolderMail32!!
        }
        _FolderMail32 = ImageVector.Builder(
            name = "FolderMail32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 12f)
                horizontalLineToRelative(7.6f)
                curveToRelative(0.71f, 0f, 1.4f, -0.31f, 1.87f, -0.85f)
                lineTo(15.23f, 8f)
                horizontalLineTo(25.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(3.11f)
                curveToRelative(0.35f, 0.08f, 0.69f, 0.2f, 1f, 0.36f)
                verticalLineTo(11.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 7f)
                horizontalLineTo(14.7f)
                lineToRelative(-2.26f, -2.27f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10.67f, 4f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 8.5f)
                verticalLineToRelative(15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 28f)
                horizontalLineToRelative(7.11f)
                arcToRelative(4.51f, 4.51f, 0f, false, true, -0.11f, -1f)
                horizontalLineToRelative(-7f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 23.5f)
                verticalLineTo(12f)
                close()
                moveToRelative(0f, -3.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 6.5f, 5f)
                horizontalLineToRelative(4.17f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                lineToRelative(2.35f, 2.35f)
                lineToRelative(-2.36f, 2.7f)
                curveToRelative(-0.28f, 0.32f, -0.7f, 0.51f, -1.13f, 0.51f)
                horizontalLineTo(3f)
                verticalLineTo(8.5f)
                close()
                moveTo(15f, 19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(0.2f)
                lineToRelative(-8f, 4.44f)
                lineToRelative(-8f, -4.44f)
                verticalLineTo(19f)
                close()
                moveToRelative(8.36f, 6.16f)
                lineTo(31f, 20.9f)
                verticalLineTo(27f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(18f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-6.09f)
                lineToRelative(7.64f, 4.25f)
                curveToRelative(0.22f, 0.12f, 0.5f, 0.12f, 0.72f, 0f)
                close()
            }
        }.build()
        return _FolderMail32!!
    }

@Suppress("ObjectPropertyName")
private var _FolderMail32: ImageVector? = null
