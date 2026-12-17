package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderArrowRight28: ImageVector
    get() {
        if (_FolderArrowRight28 != null) {
            return _FolderArrowRight28!!
        }
        _FolderArrowRight28 = ImageVector.Builder(
            name = "FolderArrowRight28",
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
                verticalLineToRelative(4.65f)
                curveToRelative(-0.44f, -0.48f, -0.95f, -0.9f, -1.5f, -1.25f)
                verticalLineToRelative(-3.4f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-8.69f)
                lineToRelative(-2.2f, 2.2f)
                curveToRelative(-0.51f, 0.51f, -1.2f, 0.8f, -1.94f, 0.8f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(9.75f)
                curveToRelative(0f, 1.24f, 1.01f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(7.87f)
                curveToRelative(0.24f, 0.54f, 0.53f, 1.04f, 0.88f, 1.5f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 20.25f)
                verticalLineTo(9.83f)
                close()
                moveTo(20.5f, 13f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 0f, 13f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 0f, -13f)
                close()
                moveToRelative(-4f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6.8f)
                lineToRelative(-2.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.35f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(23.29f, 19f)
                horizontalLineTo(16.5f)
                close()
            }
        }.build()
        return _FolderArrowRight28!!
    }

@Suppress("ObjectPropertyName")
private var _FolderArrowRight28: ImageVector? = null
