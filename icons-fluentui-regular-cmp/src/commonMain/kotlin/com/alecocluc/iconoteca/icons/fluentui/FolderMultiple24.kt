package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderMultiple24: ImageVector
    get() {
        if (_FolderMultiple24 != null) {
            return _FolderMultiple24!!
        }
        _FolderMultiple24 = ImageVector.Builder(
            name = "FolderMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 8.5f)
                curveToRelative(0.9f, 0.58f, 1.5f, 1.6f, 1.5f, 2.75f)
                verticalLineToRelative(4f)
                arcTo(5.75f, 5.75f, 0f, false, true, 16.25f, 21f)
                horizontalLineToRelative(-8.5f)
                curveToRelative(-1.15f, 0f, -2.17f, -0.6f, -2.74f, -1.5f)
                horizontalLineToRelative(11.24f)
                curveToRelative(2.35f, 0f, 4.25f, -1.9f, 4.25f, -4.25f)
                verticalLineTo(8.51f)
                close()
                moveTo(7.4f, 3f)
                curveToRelative(0.58f, 0f, 1.13f, 0.22f, 1.55f, 0.62f)
                curveToRelative(0.48f, 0.46f, 1.27f, 1.23f, 1.88f, 1.88f)
                horizontalLineToRelative(5.42f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-11f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 15.25f)
                verticalLineToRelative(-9f)
                curveTo(2f, 4.45f, 3.46f, 3f, 5.25f, 3f)
                horizontalLineToRelative(2.16f)
                close()
                moveToRelative(3.43f, 4f)
                curveToRelative(-0.6f, 0.65f, -1.4f, 1.42f, -1.88f, 1.88f)
                curveToRelative(-0.42f, 0.4f, -0.97f, 0.62f, -1.54f, 0.62f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(5.75f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(11f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-6.5f)
                curveTo(18f, 7.78f, 17.22f, 7f, 16.25f, 7f)
                horizontalLineToRelative(-5.42f)
                close()
                moveTo(5.25f, 4.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(3.9f)
                curveToRelative(0.2f, 0f, 0.38f, -0.07f, 0.51f, -0.2f)
                curveToRelative(0.41f, -0.4f, 1.04f, -1f, 1.56f, -1.55f)
                arcTo(59.41f, 59.41f, 0f, false, false, 7.91f, 4.7f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, -0.5f, -0.2f)
                horizontalLineTo(5.25f)
                close()
            }
        }.build()
        return _FolderMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _FolderMultiple24: ImageVector? = null
