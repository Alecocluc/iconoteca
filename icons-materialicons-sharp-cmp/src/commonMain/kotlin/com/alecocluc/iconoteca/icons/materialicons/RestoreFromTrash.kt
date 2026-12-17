package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.RestoreFromTrash: ImageVector
    get() {
        if (_RestoreFromTrash != null) {
            return _RestoreFromTrash!!
        }
        _RestoreFromTrash = ImageVector.Builder(
            name = "RestoreFromTrash",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 21f)
                horizontalLineToRelative(12f)
                verticalLineTo(7f)
                horizontalLineTo(6f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(6f, -11f)
                lineToRelative(4f, 4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-4f)
                horizontalLineTo(8f)
                lineToRelative(4f, -4f)
                close()
                moveToRelative(3.5f, -6f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(-5f)
                lineToRelative(-1f, 1f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(14f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _RestoreFromTrash!!
    }

@Suppress("ObjectPropertyName")
private var _RestoreFromTrash: ImageVector? = null
