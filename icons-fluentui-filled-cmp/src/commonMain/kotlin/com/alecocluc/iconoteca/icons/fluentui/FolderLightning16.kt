package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderLightning16: ImageVector
    get() {
        if (_FolderLightning16 != null) {
            return _FolderLightning16!!
        }
        _FolderLightning16 = ImageVector.Builder(
            name = "FolderLightning16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 2f)
                horizontalLineToRelative(2.09f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                lineTo(8f, 3.79f)
                lineTo(5.94f, 5.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                horizontalLineTo(1f)
                verticalLineTo(4.5f)
                close()
                moveTo(1f, 7f)
                verticalLineToRelative(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 14f)
                horizontalLineToRelative(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.38f, -2.08f)
                lineToRelative(2.08f, -5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10.58f, 6f)
                horizontalLineToRelative(3.48f)
                curveToRelative(0.36f, 0f, 0.68f, 0.12f, 0.93f, 0.33f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 4f)
                horizontalLineTo(9.2f)
                lineTo(6.66f, 6.56f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.59f, 7f)
                horizontalLineTo(1f)
                close()
                moveToRelative(7.5f, 6f)
                horizontalLineToRelative(1.75f)
                lineToRelative(-0.59f, 2.36f)
                curveToRelative(-0.12f, 0.48f, 0.46f, 0.83f, 0.83f, 0.49f)
                lineToRelative(4.87f, -4.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.51f, -1.3f)
                horizontalLineToRelative(-1.1f)
                lineToRelative(0.78f, -2.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, -0.66f)
                horizontalLineToRelative(-3.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.3f)
                lineToRelative(-2.08f, 5f)
                curveToRelative(-0.14f, 0.34f, 0.1f, 0.7f, 0.46f, 0.7f)
                close()
            }
        }.build()
        return _FolderLightning16!!
    }

@Suppress("ObjectPropertyName")
private var _FolderLightning16: ImageVector? = null
