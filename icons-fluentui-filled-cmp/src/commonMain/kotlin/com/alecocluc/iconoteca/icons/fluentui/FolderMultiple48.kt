package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderMultiple48: ImageVector
    get() {
        if (_FolderMultiple48 != null) {
            return _FolderMultiple48!!
        }
        _FolderMultiple48 = ImageVector.Builder(
            name = "FolderMultiple48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41.48f, 15.74f)
                arcTo(6.24f, 6.24f, 0f, false, true, 44f, 20.75f)
                verticalLineToRelative(9.5f)
                curveTo(44f, 36.19f, 39.19f, 41f, 33.25f, 41f)
                horizontalLineToRelative(-18.5f)
                arcToRelative(6.24f, 6.24f, 0f, false, true, -5.02f, -2.52f)
                lineToRelative(0.52f, 0.02f)
                horizontalLineToRelative(23f)
                curveToRelative(4.55f, 0f, 8.25f, -3.7f, 8.25f, -8.25f)
                verticalLineToRelative(-14f)
                curveToRelative(0f, -0.17f, 0f, -0.34f, -0.02f, -0.51f)
                close()
                moveTo(33.25f, 10f)
                curveToRelative(3.45f, 0f, 6.25f, 2.8f, 6.25f, 6.25f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 3.45f, -2.8f, 6.25f, -6.25f, 6.25f)
                horizontalLineToRelative(-23f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 30.25f)
                verticalLineTo(17f)
                horizontalLineToRelative(11.76f)
                curveToRelative(1.12f, 0f, 2.2f, -0.45f, 3f, -1.25f)
                lineTo(24.52f, 10f)
                horizontalLineToRelative(8.73f)
                close()
                moveToRelative(-17.5f, -4.5f)
                curveToRelative(1.13f, 0f, 2.22f, 0.45f, 3.01f, 1.25f)
                lineToRelative(2.74f, 2.73f)
                lineToRelative(-4.5f, 4.5f)
                curveToRelative(-0.33f, 0.34f, -0.78f, 0.52f, -1.24f, 0.52f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2.75f)
                curveTo(4f, 8.3f, 6.8f, 5.5f, 10.25f, 5.5f)
                horizontalLineToRelative(5.5f)
                close()
            }
        }.build()
        return _FolderMultiple48!!
    }

@Suppress("ObjectPropertyName")
private var _FolderMultiple48: ImageVector? = null
