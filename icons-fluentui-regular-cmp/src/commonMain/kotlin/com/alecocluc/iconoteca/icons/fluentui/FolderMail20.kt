package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderMail20: ImageVector
    get() {
        if (_FolderMail20 != null) {
            return _FolderMail20!!
        }
        _FolderMail20 = ImageVector.Builder(
            name = "FolderMail20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(4.55f)
                arcToRelative(2.51f, 2.51f, 0f, false, true, -0.05f, -0.5f)
                verticalLineTo(16f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(4.09f)
                curveToRelative(0.4f, 0f, 0.78f, -0.16f, 1.06f, -0.44f)
                lineTo(9.7f, 6f)
                horizontalLineToRelative(5.79f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.17f, 0f, 0.34f, 0.02f, 0.5f, 0.05f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 5f)
                horizontalLineTo(9.7f)
                lineTo(8.23f, 3.51f)
                arcTo(1.75f, 1.75f, 0f, false, false, 6.98f, 3f)
                horizontalLineTo(4.5f)
                close()
                moveTo(3f, 5.5f)
                curveTo(3f, 4.67f, 3.67f, 4f, 4.5f, 4f)
                horizontalLineToRelative(2.48f)
                curveToRelative(0.2f, 0f, 0.4f, 0.08f, 0.53f, 0.22f)
                lineTo(8.8f, 5.5f)
                lineTo(7.44f, 6.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                horizontalLineTo(3f)
                verticalLineTo(5.5f)
                close()
                moveToRelative(7.01f, 6.8f)
                lineToRelative(4.5f, 2.63f)
                lineTo(19f, 12.5f)
                verticalLineToRelative(-0.01f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.76f, 0f, -1.4f, 0.57f, -1.49f, 1.3f)
                close()
                moveTo(19f, 13.64f)
                lineToRelative(-4.26f, 2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0f)
                lineTo(10f, 13.44f)
                verticalLineToRelative(3.05f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2.86f)
                close()
            }
        }.build()
        return _FolderMail20!!
    }

@Suppress("ObjectPropertyName")
private var _FolderMail20: ImageVector? = null
