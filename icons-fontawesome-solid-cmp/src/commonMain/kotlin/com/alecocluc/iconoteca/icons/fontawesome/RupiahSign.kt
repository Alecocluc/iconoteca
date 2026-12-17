package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RupiahSign: ImageVector
    get() {
        if (_RupiahSign != null) {
            return _RupiahSign!!
        }
        _RupiahSign = ImageVector.Builder(
            name = "RupiahSign",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 64f)
                curveTo(0f, 46.3f, 14.3f, 32f, 32f, 32f)
                lineToRelative(80f, 0f)
                curveToRelative(79.5f, 0f, 144f, 64.5f, 144f, 144f)
                curveToRelative(0f, 54.3f, -30f, 101.5f, -74.4f, 126.1f)
                lineToRelative(41f, 136.7f)
                curveToRelative(5.1f, 16.9f, -4.5f, 34.8f, -21.5f, 39.8f)
                reflectiveCurveToRelative(-34.8f, -4.5f, -39.8f, -21.5f)
                lineTo(120.1f, 319.8f)
                curveToRelative(-2.7f, 0.1f, -5.4f, 0.2f, -8.1f, 0.2f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveTo(0f, 465.7f, 0f, 448f)
                lineTo(0f, 64f)
                close()
                moveTo(64f, 256f)
                lineToRelative(48f, 0f)
                curveToRelative(44.2f, 0f, 80f, -35.8f, 80f, -80f)
                reflectiveCurveToRelative(-35.8f, -80f, -80f, -80f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, 160f)
                close()
                moveToRelative(256f, -32f)
                lineToRelative(80f, 0f)
                curveToRelative(61.9f, 0f, 112f, 50.1f, 112f, 112f)
                reflectiveCurveTo(461.9f, 448f, 400f, 448f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveToRelative(80f, 160f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                reflectiveCurveToRelative(-21.5f, -48f, -48f, -48f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(48f, 0f)
                close()
            }
        }.build()
        return _RupiahSign!!
    }

@Suppress("ObjectPropertyName")
private var _RupiahSign: ImageVector? = null
