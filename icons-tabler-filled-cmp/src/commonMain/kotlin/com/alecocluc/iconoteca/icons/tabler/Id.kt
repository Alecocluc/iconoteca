package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.Id: ImageVector
    get() {
        if (_Id != null) {
            return _Id!!
        }
        _Id = ImageVector.Builder(
            name = "Id",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 3f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(10f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineToRelative(-12f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineToRelative(-10f)
                quadToRelative(0f, -0.053f, 0.005f, -0.102f)
                arcToRelative(3.994f, 3.994f, 0f, false, true, 3.995f, -3.898f)
                close()
                moveToRelative(-1f, 12f)
                horizontalLineToRelative(-10f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                moveToRelative(-8f, -8f)
                arcToRelative(2.995f, 2.995f, 0f, false, false, -2.995f, 2.898f)
                arcToRelative(1f, 1f, 0f, false, false, -0.005f, 0.102f)
                arcToRelative(3f, 3f, 0f, true, false, 3f, -3f)
                moveToRelative(8f, 4f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                moveToRelative(0f, -4f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
            }
        }.build()
        return _Id!!
    }

@Suppress("ObjectPropertyName")
private var _Id: ImageVector? = null
