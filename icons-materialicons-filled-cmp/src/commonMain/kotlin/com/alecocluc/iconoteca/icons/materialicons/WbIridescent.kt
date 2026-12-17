package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.WbIridescent: ImageVector
    get() {
        if (_WbIridescent != null) {
            return _WbIridescent!!
        }
        _WbIridescent = ImageVector.Builder(
            name = "WbIridescent",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 14.5f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-6f)
                horizontalLineTo(5f)
                verticalLineToRelative(6f)
                close()
                moveTo(11f, 0.55f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(2f)
                verticalLineTo(0.55f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(8.04f, 2.5f)
                lineToRelative(-1.79f, 1.79f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(1.8f, -1.79f)
                lineToRelative(-1.42f, -1.41f)
                close()
                moveTo(13f, 22.45f)
                verticalLineTo(19.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2.95f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(7.45f, -3.91f)
                lineToRelative(-1.8f, -1.79f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(1.79f, 1.8f)
                lineToRelative(1.42f, -1.42f)
                close()
                moveTo(3.55f, 4.46f)
                lineToRelative(1.79f, 1.79f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-1.79f, -1.79f)
                lineToRelative(-1.41f, 1.41f)
                close()
                moveToRelative(1.41f, 15.49f)
                lineToRelative(1.79f, -1.8f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(-1.79f, 1.79f)
                lineToRelative(1.41f, 1.42f)
                close()
            }
        }.build()
        return _WbIridescent!!
    }

@Suppress("ObjectPropertyName")
private var _WbIridescent: ImageVector? = null
