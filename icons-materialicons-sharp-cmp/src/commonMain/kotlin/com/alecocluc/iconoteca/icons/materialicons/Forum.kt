package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Forum: ImageVector
    get() {
        if (_Forum != null) {
            return _Forum!!
        }
        _Forum = ImageVector.Builder(
            name = "Forum",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 6f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(9f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(12f)
                lineToRelative(4f, 4f)
                verticalLineTo(6f)
                close()
                moveToRelative(-5f, 7f)
                verticalLineTo(2f)
                horizontalLineTo(2f)
                verticalLineToRelative(15f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(11f)
                close()
            }
        }.build()
        return _Forum!!
    }

@Suppress("ObjectPropertyName")
private var _Forum: ImageVector? = null
