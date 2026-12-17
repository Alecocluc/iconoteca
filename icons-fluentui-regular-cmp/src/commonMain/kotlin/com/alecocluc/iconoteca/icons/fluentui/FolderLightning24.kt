package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FolderLightning24: ImageVector
    get() {
        if (_FolderLightning24 != null) {
            return _FolderLightning24!!
        }
        _FolderLightning24 = ImageVector.Builder(
            name = "FolderLightning24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 6.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(4.63f)
                curveToRelative(0.2f, 0f, 0.39f, -0.08f, 0.53f, -0.22f)
                lineToRelative(1.53f, -1.53f)
                lineToRelative(-1.53f, -1.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.53f, -0.22f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                close()
                moveToRelative(-1.5f, 0f)
                curveTo(2f, 4.45f, 3.46f, 3f, 5.25f, 3f)
                horizontalLineToRelative(2.88f)
                curveToRelative(0.6f, 0f, 1.17f, 0.24f, 1.59f, 0.66f)
                lineToRelative(1.84f, 1.84f)
                horizontalLineToRelative(7.19f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineTo(11f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-7.19f)
                lineTo(9.72f, 8.84f)
                curveToRelative(-0.42f, 0.42f, -1f, 0.66f, -1.6f, 0.66f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(8.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(8.13f)
                curveToRelative(0.27f, 0.3f, 0.66f, 0.5f, 1.12f, 0.5f)
                horizontalLineToRelative(1.72f)
                lineToRelative(-0.25f, 1f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveTo(17.32f, 12f)
                horizontalLineToRelative(4.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.43f, 0.75f)
                lineTo(20.75f, 16f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.64f, 0f, 0.99f, 0.76f, 0.56f, 1.24f)
                lineTo(18f, 22.75f)
                curveToRelative(-0.5f, 0.58f, -1.45f, 0.09f, -1.26f, -0.66f)
                lineTo(17.5f, 19f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, -0.71f)
                lineToRelative(2.82f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.45f, -0.29f)
                close()
            }
        }.build()
        return _FolderLightning24!!
    }

@Suppress("ObjectPropertyName")
private var _FolderLightning24: ImageVector? = null
