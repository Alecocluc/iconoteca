package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Angular: ImageVector
    get() {
        if (_Angular != null) {
            return _Angular!!
        }
        _Angular = ImageVector.Builder(
            name = "Angular",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(185.7f, 268.1f)
                lineToRelative(76.2f, 0f)
                lineToRelative(-38.1f, -91.6f)
                lineToRelative(-38.1f, 91.6f)
                close()
                moveTo(223.8f, 32f)
                lineTo(16f, 106.4f)
                lineTo(47.8f, 382.1f)
                lineTo(223.8f, 480f)
                lineTo(399.8f, 382.1f)
                lineTo(431.6f, 106.4f)
                lineTo(223.8f, 32f)
                close()
                moveTo(354f, 373.8f)
                lineToRelative(-48.6f, 0f)
                lineToRelative(-26.2f, -65.4f)
                lineToRelative(-110.6f, 0f)
                lineToRelative(-26.2f, 65.4f)
                lineToRelative(-48.7f, 0f)
                lineToRelative(130.1f, -292.3f)
                lineToRelative(130.2f, 292.3f)
                close()
            }
        }.build()
        return _Angular!!
    }

@Suppress("ObjectPropertyName")
private var _Angular: ImageVector? = null
