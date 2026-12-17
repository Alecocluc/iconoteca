package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.ThinkPeaks: ImageVector
    get() {
        if (_ThinkPeaks != null) {
            return _ThinkPeaks!!
        }
        _ThinkPeaks = ImageVector.Builder(
            name = "ThinkPeaks",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(465.4f, 409.4f)
                lineToRelative(87.1f, -150.2f)
                lineToRelative(-32f, -0.3f)
                lineToRelative(-55.1f, 95f)
                lineToRelative(-206.2f, -353.9f)
                lineToRelative(-236.2f, 407.4f)
                lineToRelative(32f, 0.3f)
                lineToRelative(204.2f, -352.1f)
                lineToRelative(206.2f, 353.8f)
                close()
                moveTo(110.1f, 365.3f)
                lineToRelative(32.1f, 0f)
                lineToRelative(117.4f, -202.5f)
                lineToRelative(203.4f, 349.1f)
                lineToRelative(32.5f, 0.1f)
                lineToRelative(-235.8f, -404.6f)
                lineToRelative(-149.6f, 257.9f)
                close()
            }
        }.build()
        return _ThinkPeaks!!
    }

@Suppress("ObjectPropertyName")
private var _ThinkPeaks: ImageVector? = null
