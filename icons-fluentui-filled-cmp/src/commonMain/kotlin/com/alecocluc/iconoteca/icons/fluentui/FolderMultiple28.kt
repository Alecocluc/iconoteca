package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderMultiple28: ImageVector
    get() {
        if (_FolderMultiple28 != null) {
            return _FolderMultiple28!!
        }
        _FolderMultiple28 = ImageVector.Builder(
            name = "FolderMultiple28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.47f, 9.23f)
                arcTo(3.74f, 3.74f, 0f, false, true, 26f, 12.25f)
                verticalLineToRelative(5.5f)
                curveTo(26f, 21.2f, 23.2f, 24f, 19.75f, 24f)
                horizontalLineTo(8.25f)
                curveToRelative(-1.24f, 0f, -2.34f, -0.6f, -3.02f, -1.53f)
                curveToRelative(0.17f, 0.02f, 0.35f, 0.03f, 0.52f, 0.03f)
                horizontalLineToRelative(14f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.75f, -4.75f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -0.18f, 0f, -0.35f, -0.03f, -0.52f)
                close()
                moveTo(19.75f, 6f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineToRelative(8f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineToRelative(-14f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 17.75f)
                verticalLineTo(10.5f)
                horizontalLineToRelative(6.17f)
                curveToRelative(0.73f, 0f, 1.43f, -0.29f, 1.95f, -0.8f)
                lineTo(13.8f, 6f)
                horizontalLineToRelative(5.94f)
                close()
                moveTo(8.17f, 3f)
                curveToRelative(0.73f, 0f, 1.43f, 0.29f, 1.95f, 0.8f)
                lineTo(12f, 5.7f)
                lineTo(9.06f, 8.63f)
                curveToRelative(-0.24f, 0.24f, -0.56f, 0.37f, -0.89f, 0.37f)
                horizontalLineTo(2f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(2.42f)
                close()
            }
        }.build()
        return _FolderMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _FolderMultiple28: ImageVector? = null
