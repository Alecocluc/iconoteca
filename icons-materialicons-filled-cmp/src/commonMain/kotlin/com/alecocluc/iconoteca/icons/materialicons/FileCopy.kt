package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.FileCopy: ImageVector
    get() {
        if (_FileCopy != null) {
            return _FileCopy!!
        }
        _FileCopy = ImageVector.Builder(
            name = "FileCopy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 1f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                horizontalLineToRelative(12f)
                verticalLineTo(1f)
                close()
                moveToRelative(-1f, 4f)
                lineToRelative(6f, 6f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineTo(7.99f)
                curveTo(6.89f, 23f, 6f, 22.1f, 6f, 21f)
                lineToRelative(0.01f, -14f)
                curveToRelative(0f, -1.1f, 0.89f, -2f, 1.99f, -2f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(-1f, 7f)
                horizontalLineToRelative(5.5f)
                lineTo(14f, 6.5f)
                verticalLineTo(12f)
                close()
            }
        }.build()
        return _FileCopy!!
    }

@Suppress("ObjectPropertyName")
private var _FileCopy: ImageVector? = null
