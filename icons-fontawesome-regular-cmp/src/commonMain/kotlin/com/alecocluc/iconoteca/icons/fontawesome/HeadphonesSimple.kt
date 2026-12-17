package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.HeadphonesSimple: ImageVector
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
                moveTo(48f, 224f)
                curveToRelative(0f, -97.2f, 78.8f, -176f, 176f, -176f)
                reflectiveCurveToRelative(176f, 78.8f, 176f, 176f)
                lineToRelative(0f, 44.8f)
                curveToRelative(-14.1f, -8.2f, -30.5f, -12.8f, -48f, -12.8f)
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
                curveToRelative(-17.5f, 0f, -33.9f, 4.7f, -48f, 12.8f)
                lineTo(48f, 224f)
                close()
                moveToRelative(0f, 128f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, 128f)
                lineToRelative(-16f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -32f)
                close()
                moveToRelative(352f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-16f, 0f)
                lineToRelative(0f, -128f)
                lineToRelative(16f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                close()
            }
        }.build()
        return _HeadphonesSimple!!
    }

@Suppress("ObjectPropertyName")
private var _HeadphonesSimple: ImageVector? = null
