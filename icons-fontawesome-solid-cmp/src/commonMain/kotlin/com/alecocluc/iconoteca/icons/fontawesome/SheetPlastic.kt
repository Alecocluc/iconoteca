package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SheetPlastic: ImageVector
    get() {
        if (_SheetPlastic != null) {
            return _SheetPlastic!!
        }
        _SheetPlastic = ImageVector.Builder(
            name = "SheetPlastic",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(149.5f, 0f)
                curveToRelative(17f, 0f, 33.3f, -6.7f, 45.3f, -18.7f)
                lineTo(365.3f, 386.7f)
                curveToRelative(12f, -12f, 18.7f, -28.3f, 18.7f, -45.3f)
                lineTo(384f, 64f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 0f)
                curveTo(28.7f, 0f, 0f, 28.7f, 0f, 64f)
                lineTo(0f, 448f)
                close()
                moveToRelative(208f, 5.5f)
                lineToRelative(0f, -93.5f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(93.5f, 0f)
                lineToRelative(-117.5f, 117.5f)
                close()
                moveTo(153f, 105f)
                lineToRelative(-48f, 48f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(48f, -48f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, 24.6f, 0f, 33.9f)
                close()
                moveToRelative(96f, 32f)
                lineTo(137f, 249f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, -24.6f, 0f, -33.9f)
                lineTo(215f, 103f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, 24.6f, 0f, 33.9f)
                close()
            }
        }.build()
        return _SheetPlastic!!
    }

@Suppress("ObjectPropertyName")
private var _SheetPlastic: ImageVector? = null
