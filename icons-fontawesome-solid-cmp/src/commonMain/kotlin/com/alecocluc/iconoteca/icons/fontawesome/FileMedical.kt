package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FileMedical: ImageVector
    get() {
        if (_FileMedical != null) {
            return _FileMedical!!
        }
        _FileMedical = ImageVector.Builder(
            name = "FileMedical",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 64f)
                curveTo(0f, 28.7f, 28.7f, 0f, 64f, 0f)
                lineTo(213.5f, 0f)
                curveToRelative(17f, 0f, 33.3f, 6.7f, 45.3f, 18.7f)
                lineTo(365.3f, 125.3f)
                curveToRelative(12f, 12f, 18.7f, 28.3f, 18.7f, 45.3f)
                lineTo(384f, 448f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 64f)
                close()
                moveToRelative(208f, -5.5f)
                lineToRelative(0f, 93.5f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineTo(325.5f, 176f)
                lineTo(208f, 58.5f)
                close()
                moveTo(160f, 280f)
                lineToRelative(0f, 40f)
                lineToRelative(-40f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(40f, 0f)
                lineToRelative(0f, 40f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -40f)
                lineToRelative(40f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-40f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-32f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                close()
            }
        }.build()
        return _FileMedical!!
    }

@Suppress("ObjectPropertyName")
private var _FileMedical: ImageVector? = null
