package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderAdd32: ImageVector
    get() {
        if (_FolderAdd32 != null) {
            return _FolderAdd32!!
        }
        _FolderAdd32 = ImageVector.Builder(
            name = "FolderAdd32",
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
                verticalLineToRelative(4.3f)
                curveToRelative(-0.6f, -0.55f, -1.27f, -1f, -2f, -1.36f)
                verticalLineTo(12f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineTo(15.41f)
                lineToRelative(-2.47f, 2.47f)
                arcTo(3.5f, 3.5f, 0f, false, true, 10.46f, 13f)
                horizontalLineTo(4f)
                verticalLineToRelative(10.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 26f)
                horizontalLineToRelative(9.01f)
                curveToRelative(0.25f, 0.71f, 0.6f, 1.38f, 1f, 2f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 23.5f)
                verticalLineToRelative(-15f)
                close()
                moveToRelative(22f, 22f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, 15f)
                close()
                moveToRelative(1f, -12.25f)
                verticalLineTo(22f)
                horizontalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(25f)
                verticalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(23.5f)
                horizontalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.75f)
                verticalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _FolderAdd32!!
    }

@Suppress("ObjectPropertyName")
private var _FolderAdd32: ImageVector? = null
