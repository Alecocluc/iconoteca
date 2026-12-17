package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ToiletPaperSlash: ImageVector
    get() {
        if (_ToiletPaperSlash != null) {
            return _ToiletPaperSlash!!
        }
        _ToiletPaperSlash = ImageVector.Builder(
            name = "ToiletPaperSlash",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41f, -24.9f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveTo(-2.3f, -0.3f, 7f, 9.1f)
                lineToRelative(528f, 528f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-94.5f, -94.5f)
                curveToRelative(40.2f, -23f, 69.5f, -96.9f, 69.5f, -184.6f)
                curveToRelative(0f, -106f, -43f, -192f, -96f, -192f)
                reflectiveCurveToRelative(-96f, 86f, -96f, 192f)
                curveToRelative(0f, 24.1f, 2.2f, 47.2f, 6.3f, 68.4f)
                lineTo(304f, 238.2f)
                lineTo(304f, 224f)
                curveToRelative(0f, -58.9f, 11.8f, -114.5f, 33.2f, -157.2f)
                curveToRelative(5.9f, -11.7f, 13.1f, -23.7f, 21.9f, -34.8f)
                lineTo(128f, 32f)
                curveToRelative(-8.3f, 0f, -16.4f, 2.1f, -24.1f, 6.1f)
                lineToRelative(-63f, -63f)
                close()
                moveTo(32f, 224f)
                lineToRelative(0f, 264f)
                curveToRelative(0f, 30.9f, 25.1f, 56f, 56f, 56f)
                lineToRelative(160f, 0f)
                curveToRelative(30.9f, 0f, 56f, -25.1f, 56f, -56f)
                lineToRelative(0f, -114.2f)
                lineToRelative(-256f, -256f)
                curveTo(37.9f, 148.2f, 32f, 184.7f, 32f, 224f)
                close()
                moveToRelative(416f, 64f)
                curveToRelative(-17.7f, 0f, -32f, -28.7f, -32f, -64f)
                reflectiveCurveToRelative(14.3f, -64f, 32f, -64f)
                reflectiveCurveToRelative(32f, 28.7f, 32f, 64f)
                reflectiveCurveToRelative(-14.3f, 64f, -32f, 64f)
                close()
            }
        }.build()
        return _ToiletPaperSlash!!
    }

@Suppress("ObjectPropertyName")
private var _ToiletPaperSlash: ImageVector? = null
