package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderMail32: ImageVector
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
                moveTo(2f, 8.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(3.96f)
                curveToRelative(0.93f, 0f, 1.82f, 0.37f, 2.48f, 1.03f)
                lineTo(15f, 7.09f)
                lineToRelative(-3.47f, 3.47f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.07f, 0.44f)
                horizontalLineTo(2f)
                verticalLineTo(8.5f)
                close()
                moveTo(2f, 13f)
                verticalLineToRelative(10.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 28f)
                horizontalLineToRelative(7.11f)
                arcToRelative(4.51f, 4.51f, 0f, false, true, -0.11f, -1f)
                verticalLineToRelative(-8f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, -4.5f)
                horizontalLineToRelative(10f)
                curveToRelative(0.72f, 0f, 1.4f, 0.17f, 2f, 0.47f)
                verticalLineTo(12f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, -4.5f)
                horizontalLineToRelative(-8.09f)
                lineToRelative(-4.47f, 4.47f)
                arcTo(3.5f, 3.5f, 0f, false, true, 10.46f, 13f)
                horizontalLineTo(2f)
                close()
                moveToRelative(13f, 6f)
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
