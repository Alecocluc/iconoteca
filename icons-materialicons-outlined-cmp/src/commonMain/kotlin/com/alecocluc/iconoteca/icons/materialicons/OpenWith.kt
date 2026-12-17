package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.OpenWith: ImageVector
    get() {
        if (_OpenWith != null) {
            return _OpenWith!!
        }
        _OpenWith = ImageVector.Builder(
            name = "OpenWith",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 9f)
                horizontalLineToRelative(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(3f)
                lineToRelative(-5f, -5f)
                lineToRelative(-5f, 5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(-1f, 1f)
                horizontalLineTo(6f)
                verticalLineTo(7f)
                lineToRelative(-5f, 5f)
                lineToRelative(5f, 5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(14f, 2f)
                lineToRelative(-5f, -5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                lineToRelative(5f, -5f)
                close()
                moveToRelative(-9f, 3f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(3f)
                horizontalLineTo(7f)
                lineToRelative(5f, 5f)
                lineToRelative(5f, -5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _OpenWith!!
    }

@Suppress("ObjectPropertyName")
private var _OpenWith: ImageVector? = null
