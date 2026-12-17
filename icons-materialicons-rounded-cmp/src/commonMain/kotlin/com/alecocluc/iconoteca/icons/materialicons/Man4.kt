package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Man4: ImageVector
    get() {
        if (_Man4 != null) {
            return _Man4!!
        }
        _Man4 = ImageVector.Builder(
            name = "Man4",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.75f, 7f)
                horizontalLineToRelative(-3.5f)
                curveTo(9.04f, 7f, 8.11f, 8.07f, 8.27f, 9.26f)
                lineTo(9.82f, 20.7f)
                curveToRelative(0.1f, 0.74f, 0.74f, 1.3f, 1.49f, 1.3f)
                horizontalLineToRelative(1.38f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.49f, -1.3f)
                lineToRelative(1.56f, -11.44f)
                curveTo(15.89f, 8.07f, 14.96f, 7f, 13.75f, 7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
        }.build()
        return _Man4!!
    }

@Suppress("ObjectPropertyName")
private var _Man4: ImageVector? = null
