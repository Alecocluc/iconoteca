package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.FolderDelete: ImageVector
    get() {
        if (_FolderDelete != null) {
            return _FolderDelete!!
        }
        _FolderDelete = ImageVector.Builder(
            name = "FolderDelete",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 6f)
                verticalLineToRelative(14f)
                horizontalLineTo(2f)
                verticalLineTo(4f)
                horizontalLineToRelative(8f)
                lineToRelative(2f, 2f)
                horizontalLineToRelative(10f)
                close()
                moveToRelative(-5.5f, 4f)
                verticalLineTo(9f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineTo(12f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1f)
                verticalLineTo(17f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5.5f)
                horizontalLineToRelative(1f)
                verticalLineTo(10f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(0f, 5.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _FolderDelete!!
    }

@Suppress("ObjectPropertyName")
private var _FolderDelete: ImageVector? = null
