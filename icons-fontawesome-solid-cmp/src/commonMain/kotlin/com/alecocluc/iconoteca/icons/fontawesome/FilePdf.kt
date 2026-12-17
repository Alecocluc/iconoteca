package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FilePdf: ImageVector
    get() {
        if (_FilePdf != null) {
            return _FilePdf!!
        }
        _FilePdf = ImageVector.Builder(
            name = "FilePdf",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 0f)
                curveTo(60.7f, 0f, 32f, 28.7f, 32f, 64f)
                lineToRelative(0f, 384f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(80f, 0f)
                lineToRelative(0f, -112f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(176f, 0f)
                lineToRelative(0f, -165.5f)
                curveToRelative(0f, -17f, -6.7f, -33.3f, -18.7f, -45.3f)
                lineTo(290.7f, 18.7f)
                curveTo(278.7f, 6.7f, 262.5f, 0f, 245.5f, 0f)
                lineTo(96f, 0f)
                close()
                moveTo(357.5f, 176f)
                lineTo(264f, 176f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineTo(240f, 58.5f)
                lineTo(357.5f, 176f)
                close()
                moveTo(240f, 380f)
                curveToRelative(-11f, 0f, -20f, 9f, -20f, 20f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 11f, 9f, 20f, 20f, 20f)
                reflectiveCurveToRelative(20f, -9f, 20f, -20f)
                lineToRelative(0f, -28f)
                lineToRelative(12f, 0f)
                curveToRelative(33.1f, 0f, 60f, -26.9f, 60f, -60f)
                reflectiveCurveToRelative(-26.9f, -60f, -60f, -60f)
                lineToRelative(-32f, 0f)
                close()
                moveToRelative(32f, 80f)
                lineToRelative(-12f, 0f)
                lineToRelative(0f, -40f)
                lineToRelative(12f, 0f)
                curveToRelative(11f, 0f, 20f, 9f, 20f, 20f)
                reflectiveCurveToRelative(-9f, 20f, -20f, 20f)
                close()
                moveToRelative(96f, -80f)
                curveToRelative(-11f, 0f, -20f, 9f, -20f, 20f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 11f, 9f, 20f, 20f, 20f)
                lineToRelative(32f, 0f)
                curveToRelative(28.7f, 0f, 52f, -23.3f, 52f, -52f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -28.7f, -23.3f, -52f, -52f, -52f)
                lineToRelative(-32f, 0f)
                close()
                moveToRelative(20f, 128f)
                lineToRelative(0f, -88f)
                lineToRelative(12f, 0f)
                curveToRelative(6.6f, 0f, 12f, 5.4f, 12f, 12f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 6.6f, -5.4f, 12f, -12f, 12f)
                lineToRelative(-12f, 0f)
                close()
                moveToRelative(88f, -108f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 11f, 9f, 20f, 20f, 20f)
                reflectiveCurveToRelative(20f, -9f, 20f, -20f)
                lineToRelative(0f, -44f)
                lineToRelative(28f, 0f)
                curveToRelative(11f, 0f, 20f, -9f, 20f, -20f)
                reflectiveCurveToRelative(-9f, -20f, -20f, -20f)
                lineToRelative(-28f, 0f)
                lineToRelative(0f, -24f)
                lineToRelative(28f, 0f)
                curveToRelative(11f, 0f, 20f, -9f, 20f, -20f)
                reflectiveCurveToRelative(-9f, -20f, -20f, -20f)
                lineToRelative(-48f, 0f)
                curveToRelative(-11f, 0f, -20f, 9f, -20f, 20f)
                close()
            }
        }.build()
        return _FilePdf!!
    }

@Suppress("ObjectPropertyName")
private var _FilePdf: ImageVector? = null
