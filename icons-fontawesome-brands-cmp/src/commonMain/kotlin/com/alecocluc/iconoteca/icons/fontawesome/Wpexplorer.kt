package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Wpexplorer: ImageVector
    get() {
        if (_Wpexplorer != null) {
            return _Wpexplorer!!
        }
        _Wpexplorer = ImageVector.Builder(
            name = "Wpexplorer",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
                moveToRelative(480f, 0f)
                arcToRelative(224f, 224f, 0f, true, false, -448f, 0f)
                arcToRelative(224f, 224f, 0f, true, false, 448f, 0f)
                close()
                moveTo(160.9f, 124.6f)
                lineToRelative(86.9f, 37.1f)
                lineToRelative(-37.1f, 86.9f)
                lineToRelative(-86.9f, -37.1f)
                lineToRelative(37.1f, -86.9f)
                close()
                moveToRelative(110f, 169.1f)
                lineToRelative(46.6f, 94f)
                lineToRelative(-14.6f, 0f)
                lineToRelative(-50f, -100f)
                lineToRelative(-48.9f, 100f)
                lineToRelative(-14f, 0f)
                lineToRelative(51.1f, -106.9f)
                lineToRelative(-22.3f, -9.4f)
                lineToRelative(6f, -14f)
                lineToRelative(68.6f, 29.1f)
                lineToRelative(-6f, 14.3f)
                lineToRelative(-16.5f, -7.1f)
                close()
                moveTo(259.1f, 177.4f)
                lineToRelative(68.6f, 29.4f)
                lineToRelative(-29.4f, 68.3f)
                lineToRelative(-68.3f, -29.1f)
                lineToRelative(29.1f, -68.6f)
                close()
                moveToRelative(80.3f, 42.9f)
                lineToRelative(54.6f, 23.1f)
                lineToRelative(-23.4f, 54.3f)
                lineToRelative(-54.3f, -23.1f)
                lineToRelative(23.1f, -54.3f)
                close()
            }
        }.build()
        return _Wpexplorer!!
    }

@Suppress("ObjectPropertyName")
private var _Wpexplorer: ImageVector? = null
