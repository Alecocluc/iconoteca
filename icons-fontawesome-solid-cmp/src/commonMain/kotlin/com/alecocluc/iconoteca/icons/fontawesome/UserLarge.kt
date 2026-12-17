package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UserLarge: ImageVector
    get() {
        if (_UserLarge != null) {
            return _UserLarge!!
        }
        _UserLarge = ImageVector.Builder(
            name = "UserLarge",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 248f)
                arcToRelative(120f, 120f, 0f, true, false, 0f, -240f)
                arcToRelative(120f, 120f, 0f, true, false, 0f, 240f)
                close()
                moveToRelative(-29.7f, 56f)
                curveTo(95.8f, 304f, 16f, 383.8f, 16f, 482.3f)
                curveTo(16f, 498.7f, 29.3f, 512f, 45.7f, 512f)
                lineToRelative(356.6f, 0f)
                curveToRelative(16.4f, 0f, 29.7f, -13.3f, 29.7f, -29.7f)
                curveToRelative(0f, -98.5f, -79.8f, -178.3f, -178.3f, -178.3f)
                lineToRelative(-59.4f, 0f)
                close()
            }
        }.build()
        return _UserLarge!!
    }

@Suppress("ObjectPropertyName")
private var _UserLarge: ImageVector? = null
