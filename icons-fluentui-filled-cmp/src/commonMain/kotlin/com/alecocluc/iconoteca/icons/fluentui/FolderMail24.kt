package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderMail24: ImageVector
    get() {
        if (_FolderMail24 != null) {
            return _FolderMail24!!
        }
        _FolderMail24 = ImageVector.Builder(
            name = "FolderMail24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                verticalLineTo(6.25f)
                curveTo(2f, 4.45f, 3.46f, 3f, 5.25f, 3f)
                horizontalLineToRelative(2.88f)
                curveToRelative(0.6f, 0f, 1.17f, 0.24f, 1.59f, 0.66f)
                lineToRelative(1.53f, 1.53f)
                lineToRelative(-2.6f, 2.59f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.52f, 0.22f)
                horizontalLineTo(2f)
                close()
                moveToRelative(0f, 1.5f)
                verticalLineToRelative(8.25f)
                curveTo(2f, 19.55f, 3.46f, 21f, 5.25f, 21f)
                horizontalLineToRelative(5.92f)
                arcToRelative(3f, 3f, 0f, false, true, -0.17f, -1f)
                verticalLineToRelative(-5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(7f)
                arcToRelative(3f, 3f, 0f, false, true, 1f, 0.17f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-5.69f)
                lineTo(9.72f, 8.84f)
                curveToRelative(-0.42f, 0.42f, -1f, 0.66f, -1.6f, 0.66f)
                horizontalLineTo(2f)
                close()
                moveToRelative(10.02f, 5.22f)
                lineToRelative(5.49f, 3.2f)
                lineTo(23f, 14.98f)
                arcTo(2f, 2f, 0f, false, false, 21f, 13f)
                horizontalLineToRelative(-7f)
                arcToRelative(2f, 2f, 0f, false, false, -1.98f, 1.72f)
                close()
                moveTo(23f, 16.11f)
                lineToRelative(-5.26f, 2.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0f)
                lineTo(12f, 15.86f)
                verticalLineTo(20f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-3.9f)
                close()
            }
        }.build()
        return _FolderMail24!!
    }

@Suppress("ObjectPropertyName")
private var _FolderMail24: ImageVector? = null
