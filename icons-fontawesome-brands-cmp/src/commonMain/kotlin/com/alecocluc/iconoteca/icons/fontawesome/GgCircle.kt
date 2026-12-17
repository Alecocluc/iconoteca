package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.GgCircle: ImageVector
    get() {
        if (_GgCircle != null) {
            return _GgCircle!!
        }
        _GgCircle = ImageVector.Builder(
            name = "GgCircle",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(257.5f, 8f)
                arcToRelative(248f, 248f, 0f, true, false, 0f, 496f)
                arcToRelative(248f, 248f, 0f, true, false, 0f, -496f)
                close()
                moveTo(208f, 382.8f)
                lineToRelative(-125.7f, -125.7f)
                lineToRelative(125.7f, -125.7f)
                lineToRelative(35.2f, 35.4f)
                lineToRelative(-24.2f, 24.2f)
                lineToRelative(-11.1f, -11.1f)
                lineToRelative(-77.2f, 77.2f)
                lineToRelative(77.2f, 77.2f)
                lineToRelative(26.6f, -26.6f)
                lineToRelative(-53.1f, -52.9f)
                lineToRelative(24.4f, -24.4f)
                lineToRelative(77.2f, 77.2f)
                lineToRelative(-75f, 75.2f)
                close()
                moveToRelative(99f, -2.2f)
                lineToRelative(-35.2f, -35.2f)
                lineToRelative(24.1f, -24.4f)
                lineToRelative(11.1f, 11.1f)
                lineToRelative(77.2f, -77.2f)
                lineToRelative(-77.2f, -77.2f)
                lineToRelative(-26.5f, 26.5f)
                lineToRelative(53.1f, 52.9f)
                lineToRelative(-24.4f, 24.4f)
                lineToRelative(-77.2f, -77.2f)
                lineToRelative(75f, -75f)
                lineToRelative(125.7f, 125.7f)
                lineToRelative(-125.7f, 125.6f)
                close()
            }
        }.build()
        return _GgCircle!!
    }

@Suppress("ObjectPropertyName")
private var _GgCircle: ImageVector? = null
