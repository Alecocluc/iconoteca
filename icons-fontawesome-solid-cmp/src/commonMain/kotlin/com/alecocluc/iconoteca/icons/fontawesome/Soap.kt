package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Soap: ImageVector
    get() {
        if (_Soap != null) {
            return _Soap!!
        }
        _Soap = ImageVector.Builder(
            name = "Soap",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, -32f)
                arcToRelative(48f, 48f, 0f, true, true, 0f, 96f)
                arcToRelative(48f, 48f, 0f, true, true, 0f, -96f)
                close()
                moveTo(320f, 96f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, 128f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, -128f)
                close()
                moveTo(352f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveTo(96f, 160f)
                lineToRelative(112f, 0f)
                curveToRelative(0f, 23.8f, 7.4f, 45.9f, 20.1f, 64f)
                lineTo(160f, 224f)
                curveToRelative(-53f, 0f, -96f, 43f, -96f, 96f)
                reflectiveCurveToRelative(43f, 96f, 96f, 96f)
                lineToRelative(192f, 0f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                curveToRelative(0f, -35.1f, -18.9f, -65.9f, -47f, -82.6f)
                curveToRelative(19f, -19.8f, 30.7f, -46.6f, 31f, -76.1f)
                curveToRelative(45.4f, 7.6f, 80f, 47.1f, 80f, 94.7f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 53f, -43f, 96f, -96f, 96f)
                lineTo(96f, 480f)
                curveToRelative(-53f, 0f, -96f, -43f, -96f, -96f)
                lineTo(0f, 256f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                close()
                moveToRelative(64f, 112f)
                lineToRelative(192f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                reflectiveCurveToRelative(-21.5f, 48f, -48f, 48f)
                lineToRelative(-192f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                reflectiveCurveToRelative(21.5f, -48f, 48f, -48f)
                close()
            }
        }.build()
        return _Soap!!
    }

@Suppress("ObjectPropertyName")
private var _Soap: ImageVector? = null
