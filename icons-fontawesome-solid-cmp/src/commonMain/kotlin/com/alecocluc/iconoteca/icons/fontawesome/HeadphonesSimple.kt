package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HeadphonesSimple: ImageVector
    get() {
        if (_HeadphonesSimple != null) {
            return _HeadphonesSimple!!
        }
        _HeadphonesSimple = ImageVector.Builder(
            name = "HeadphonesSimple",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 224f)
                curveToRelative(0f, -88.4f, 71.6f, -160f, 160f, -160f)
                reflectiveCurveToRelative(160f, 71.6f, 160f, 160f)
                lineToRelative(0f, 37.5f)
                curveToRelative(-10f, -3.5f, -20.8f, -5.5f, -32f, -5.5f)
                lineToRelative(-16f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(16f, 0f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                lineToRelative(0f, -160f)
                curveTo(448f, 100.3f, 347.7f, 0f, 224f, 0f)
                reflectiveCurveTo(0f, 100.3f, 0f, 224f)
                lineTo(0f, 384f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                lineToRelative(16f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-16f, 0f)
                curveToRelative(-11.2f, 0f, -22f, 1.9f, -32f, 5.5f)
                lineTo(64f, 224f)
                close()
            }
        }.build()
        return _HeadphonesSimple!!
    }

@Suppress("ObjectPropertyName")
private var _HeadphonesSimple: ImageVector? = null
