package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FolderCopy: ImageVector
    get() {
        if (_FolderCopy != null) {
            return _FolderCopy!!
        }
        _FolderCopy = ImageVector.Builder(
            name = "FolderCopy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(11.17f, 4f)
                horizontalLineTo(7f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(14f)
                verticalLineTo(6f)
                horizontalLineToRelative(-7.83f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 4f)
                horizontalLineToRelative(-7f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(7f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                lineTo(5f, 15f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 11f)
                horizontalLineTo(7f)
                verticalLineTo(4f)
                horizontalLineToRelative(4.17f)
                lineToRelative(2f, 2f)
                horizontalLineTo(21f)
                verticalLineToRelative(9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                horizontalLineTo(1f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(17f)
                verticalLineToRelative(-2f)
                horizontalLineTo(3f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _FolderCopy!!
    }

@Suppress("ObjectPropertyName")
private var _FolderCopy: ImageVector? = null
