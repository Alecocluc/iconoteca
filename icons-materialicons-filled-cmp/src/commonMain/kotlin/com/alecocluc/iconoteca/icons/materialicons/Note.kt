package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Note: ImageVector
    get() {
        if (_Note != null) {
            return _Note!!
        }
        _Note = ImageVector.Builder(
            name = "Note",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22f, 10f)
                lineToRelative(-6f, -6f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12.01f)
                curveToRelative(0f, 1.1f, 0.9f, 1.99f, 2f, 1.99f)
                lineToRelative(16f, -0.01f)
                curveToRelative(1.1f, 0f, 2f, -0.89f, 2f, -1.99f)
                verticalLineToRelative(-8f)
                close()
                moveToRelative(-7f, -4.5f)
                lineToRelative(5.5f, 5.5f)
                horizontalLineTo(15f)
                verticalLineTo(5.5f)
                close()
            }
        }.build()
        return _Note!!
    }

@Suppress("ObjectPropertyName")
private var _Note: ImageVector? = null
