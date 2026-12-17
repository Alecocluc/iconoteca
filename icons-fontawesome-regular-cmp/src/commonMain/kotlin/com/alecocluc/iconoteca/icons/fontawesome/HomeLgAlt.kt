package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.HomeLgAlt: ImageVector
    get() {
        if (_HomeLgAlt != null) {
            return _HomeLgAlt!!
        }
        _HomeLgAlt = ImageVector.Builder(
            name = "HomeLgAlt",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 6.1f)
                curveToRelative(9.1f, -8.2f, 22.9f, -8.2f, 32f, 0f)
                lineToRelative(232f, 208f)
                curveToRelative(9.9f, 8.8f, 10.7f, 24f, 1.8f, 33.9f)
                reflectiveCurveToRelative(-24f, 10.7f, -33.9f, 1.8f)
                lineToRelative(-8f, -7.2f)
                lineToRelative(0f, 205.3f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-288f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -205.3f)
                lineToRelative(-8f, 7.2f)
                curveToRelative(-9.9f, 8.8f, -25f, 8f, -33.9f, -1.8f)
                reflectiveCurveToRelative(-8f, -25f, 1.8f, -33.9f)
                lineTo(240f, 6.1f)
                close()
                moveToRelative(16f, 50.1f)
                lineTo(96f, 199.7f)
                lineTo(96f, 448f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, -104f)
                curveToRelative(0f, -39.8f, 32.2f, -72f, 72f, -72f)
                lineToRelative(48f, 0f)
                curveToRelative(39.8f, 0f, 72f, 32.2f, 72f, 72f)
                lineToRelative(0f, 104f)
                lineToRelative(48f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -248.3f)
                lineToRelative(-160f, -143.4f)
                close()
                moveTo(208f, 464f)
                lineToRelative(96f, 0f)
                lineToRelative(0f, -104f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                lineToRelative(-48f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 104f)
                close()
            }
        }.build()
        return _HomeLgAlt!!
    }

@Suppress("ObjectPropertyName")
private var _HomeLgAlt: ImageVector? = null
