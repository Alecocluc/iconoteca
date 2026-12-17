package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderZip20: ImageVector
    get() {
        if (_FolderZip20 != null) {
            return _FolderZip20!!
        }
        _FolderZip20 = ImageVector.Builder(
            name = "FolderZip20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3.75f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(2.5f, -8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 7.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(-3f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(3f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(5.09f)
                curveToRelative(0.4f, 0f, 0.78f, -0.16f, 1.06f, -0.44f)
                lineTo(10.7f, 5f)
                horizontalLineToRelative(4.79f)
                close()
                moveToRelative(-4f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(13f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-1.5f)
                close()
                moveToRelative(1.5f, 0f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(13f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(-1.5f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(13f)
                verticalLineTo(9f)
                horizontalLineToRelative(-1.5f)
                close()
                moveTo(13f, 9f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(13f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(-1.5f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(13f)
                verticalLineTo(7f)
                horizontalLineToRelative(-1.5f)
                close()
                moveTo(6.98f, 3f)
                curveToRelative(0.47f, 0f, 0.91f, 0.18f, 1.24f, 0.51f)
                lineTo(9.5f, 4.8f)
                lineTo(7.44f, 6.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                horizontalLineTo(2f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 3f)
                horizontalLineToRelative(2.48f)
                close()
            }
        }.build()
        return _FolderZip20!!
    }

@Suppress("ObjectPropertyName")
private var _FolderZip20: ImageVector? = null
