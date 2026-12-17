package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Fan: ImageVector
    get() {
        if (_Fan != null) {
            return _Fan!!
        }
        _Fan = ImageVector.Builder(
            name = "Fan",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 144f)
                curveToRelative(0f, -79.5f, 64.5f, -144f, 144f, -144f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 152.2f)
                curveToRelative(15f, -5.3f, 31.2f, -8.2f, 48f, -8.2f)
                curveToRelative(79.5f, 0f, 144f, 64.5f, 144f, 144f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-152.2f, 0f)
                curveToRelative(5.3f, 15f, 8.2f, 31.2f, 8.2f, 48f)
                curveToRelative(0f, 79.5f, -64.5f, 144f, -144f, 144f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -152.2f)
                curveToRelative(-15f, 5.3f, -31.2f, 8.2f, -48f, 8.2f)
                curveToRelative(-79.5f, 0f, -144f, -64.5f, -144f, -144f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(152.2f, 0f)
                curveToRelative(-5.3f, -15f, -8.2f, -31.2f, -8.2f, -48f)
                close()
                moveToRelative(96f, 144f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
            }
        }.build()
        return _Fan!!
    }

@Suppress("ObjectPropertyName")
private var _Fan: ImageVector? = null
