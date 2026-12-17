package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderMail32: ImageVector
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
                moveTo(4f, 8.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(6.46f)
                curveToRelative(0.4f, 0f, 0.78f, -0.16f, 1.07f, -0.44f)
                lineToRelative(2.06f, -2.06f)
                lineToRelative(-2.06f, -2.06f)
                arcTo(1.5f, 1.5f, 0f, false, false, 10.46f, 6f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 8.5f)
                close()
                moveToRelative(-2f, 0f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(3.96f)
                curveToRelative(0.93f, 0f, 1.82f, 0.37f, 2.48f, 1.03f)
                lineTo(15.4f, 7.5f)
                horizontalLineTo(25.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 12f)
                verticalLineToRelative(2.97f)
                curveToRelative(-0.6f, -0.3f, -1.28f, -0.47f, -2f, -0.47f)
                verticalLineTo(12f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineTo(15.41f)
                lineToRelative(-2.47f, 2.47f)
                arcTo(3.5f, 3.5f, 0f, false, true, 10.46f, 13f)
                horizontalLineTo(4f)
                verticalLineToRelative(10.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 26f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.34f, 0.04f, 0.68f, 0.11f, 1f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 23.5f)
                verticalLineToRelative(-15f)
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
