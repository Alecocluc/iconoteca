package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderMultiple24: ImageVector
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
                moveToRelative(-4.25f, -3f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-11f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 15.25f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(5.4f)
                curveToRelative(0.58f, 0f, 1.14f, -0.23f, 1.56f, -0.63f)
                curveToRelative(0.8f, -0.78f, 2.53f, -2.48f, 3.37f, -3.37f)
                horizontalLineToRelative(3.92f)
                close()
                moveTo(7.41f, 3f)
                curveToRelative(0.57f, 0f, 1.12f, 0.22f, 1.54f, 0.62f)
                curveToRelative(0.4f, 0.39f, 1.03f, 1f, 1.58f, 1.57f)
                arcToRelative(215f, 215f, 0f, false, true, -2.62f, 2.6f)
                arcToRelative(0.74f, 0.74f, 0f, false, true, -0.52f, 0.21f)
                horizontalLineTo(2f)
                verticalLineTo(6.25f)
                curveTo(2f, 4.45f, 3.46f, 3f, 5.25f, 3f)
                horizontalLineToRelative(2.16f)
                close()
            }
        }.build()
        return _FolderMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _FolderMultiple24: ImageVector? = null
