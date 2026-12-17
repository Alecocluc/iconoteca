package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Sitrox: ImageVector
    get() {
        if (_Sitrox != null) {
            return _Sitrox!!
        }
        _Sitrox = ImageVector.Builder(
            name = "Sitrox",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212.4f, 0f)
                lineToRelative(0f, 0f)
                lineToRelative(235.6f, 0f)
                lineToRelative(0f, 128f)
                lineToRelative(-384f, 0f)
                curveTo(64f, 57.6f, 141.8f, 0.5f, 212.4f, 0f)
                close()
                moveToRelative(24.8f, 192f)
                lineToRelative(0f, 0f)
                curveToRelative(69.9f, 0.5f, 146.7f, 57.6f, 146.7f, 128f)
                lineToRelative(-173.2f, 0f)
                lineToRelative(0f, 0f)
                curveTo(140.9f, 319.6f, 64f, 262.4f, 64f, 192f)
                lineToRelative(173.3f, 0f)
                close()
                moveToRelative(-1.7f, 320f)
                curveToRelative(70.7f, -0.5f, 148.4f, -57.6f, 148.4f, -128f)
                lineToRelative(-384f, 0f)
                lineToRelative(0f, 128f)
                lineToRelative(235.6f, 0f)
                lineToRelative(0f, 0f)
                close()
            }
        }.build()
        return _Sitrox!!
    }

@Suppress("ObjectPropertyName")
private var _Sitrox: ImageVector? = null
