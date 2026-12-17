package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderOpenVertical24: ImageVector
    get() {
        if (_FolderOpenVertical24 != null) {
            return _FolderOpenVertical24!!
        }
        _FolderOpenVertical24 = ImageVector.Builder(
            name = "FolderOpenVertical24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 3.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(2.88f)
                curveToRelative(0f, 0.2f, -0.08f, 0.39f, -0.22f, 0.53f)
                lineToRelative(-2.06f, 2.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.22f, 0.53f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.25f, 0.04f)
                verticalLineTo(8.72f)
                curveToRelative(0f, -1.34f, -0.71f, -2.58f, -1.87f, -3.25f)
                lineTo(9.72f, 3.5f)
                horizontalLineToRelative(8.03f)
                close()
                moveTo(6.21f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 5.25f)
                verticalLineToRelative(11.04f)
                curveToRelative(0f, 1.33f, 0.72f, 2.57f, 1.88f, 3.24f)
                lineToRelative(5.25f, 3.03f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 4.87f, -2.6f)
                curveToRelative(0.08f, 0.02f, 0.16f, 0.04f, 0.25f, 0.04f)
                curveToRelative(1.8f, 0f, 3.25f, -1.45f, 3.25f, -3.25f)
                verticalLineToRelative(-5.19f)
                lineToRelative(1.84f, -1.84f)
                curveToRelative(0.42f, -0.42f, 0.66f, -1f, 0.66f, -1.6f)
                verticalLineTo(5.26f)
                curveTo(21f, 3.45f, 19.54f, 2f, 17.75f, 2f)
                horizontalLineTo(6.21f)
                close()
                moveToRelative(7.3f, 6.72f)
                verticalLineToRelative(11.03f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.63f, 1.51f)
                lineToRelative(-5.25f, -3.03f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -1.13f, -1.95f)
                verticalLineTo(5.25f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 2.63f, -1.51f)
                lineToRelative(5.25f, 3.03f)
                curveToRelative(0.7f, 0.4f, 1.12f, 1.14f, 1.12f, 1.95f)
                close()
            }
        }.build()
        return _FolderOpenVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOpenVertical24: ImageVector? = null
