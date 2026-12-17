package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowsTurnToDots: ImageVector
    get() {
        if (_ArrowsTurnToDots != null) {
            return _ArrowsTurnToDots!!
        }
        _ArrowsTurnToDots = ImageVector.Builder(
            name = "ArrowsTurnToDots",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(265.4f, -6.6f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, 32.8f, 0f, 45.3f)
                lineTo(285.3f, 64f)
                lineTo(352f, 64f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-66.7f, 0f)
                lineToRelative(25.4f, 25.4f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(-32.8f, 12.5f, -45.3f, 0f)
                lineToRelative(-80f, -80f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(80f, -80f)
                close()
                moveToRelative(-82.7f, 272f)
                lineToRelative(80f, 80f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(-80f, 80f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, -32.8f, 0f, -45.3f)
                lineTo(162.7f, 400f)
                lineTo(96f, 400f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveTo(0f, 481.7f, 0f, 464f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                lineToRelative(66.7f, 0f)
                lineToRelative(-25.4f, -25.4f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(32.8f, -12.5f, 45.3f, 0f)
                close()
                moveTo(320f, 368f)
                arcToRelative(64f, 64f, 0f, true, true, 128f, 0f)
                arcToRelative(64f, 64f, 0f, true, true, -128f, 0f)
                close()
                moveTo(64f, 160f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, -128f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, 128f)
                close()
            }
        }.build()
        return _ArrowsTurnToDots!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsTurnToDots: ImageVector? = null
