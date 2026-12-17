package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MarsDouble: ImageVector
    get() {
        if (_MarsDouble != null) {
            return _MarsDouble!!
        }
        _MarsDouble = ImageVector.Builder(
            name = "MarsDouble",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineTo(448f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -50.7f)
                lineToRelative(-95f, 95f)
                curveToRelative(19.5f, 28.4f, 31f, 62.7f, 31f, 99.8f)
                curveToRelative(0f, 97.2f, -78.8f, 176f, -176f, 176f)
                reflectiveCurveTo(0f, 401.2f, 0f, 304f)
                reflectiveCurveTo(78.8f, 128f, 176f, 128f)
                curveToRelative(37f, 0f, 71.4f, 11.4f, 99.8f, 31f)
                lineToRelative(95f, -95f)
                lineToRelative(-50.7f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
                moveTo(176f, 416f)
                arcToRelative(112f, 112f, 0f, true, false, 0f, -224f)
                arcToRelative(112f, 112f, 0f, true, false, 0f, 224f)
                close()
                moveToRelative(160f, 64f)
                curveToRelative(-6.8f, 0f, -13.4f, -0.4f, -20f, -1.1f)
                curveToRelative(23.6f, -18.9f, 43.3f, -42.5f, 57.6f, -69.4f)
                curveToRelative(43.3f, -15.5f, 74.4f, -56.9f, 74.4f, -105.5f)
                curveToRelative(0f, -25.2f, -8.3f, -48.5f, -22.4f, -67.2f)
                curveToRelative(7.1f, 2.1f, 14.6f, 3.2f, 22.4f, 3.2f)
                curveToRelative(17f, 0f, 32.7f, -5.3f, 45.7f, -14.3f)
                curveToRelative(11.7f, 23.6f, 18.3f, 50.2f, 18.3f, 78.3f)
                curveToRelative(0f, 97.2f, -78.8f, 176f, -176f, 176f)
                close()
                moveTo(528f, 157.3f)
                lineTo(528f, 32f)
                curveToRelative(0f, -11.4f, -2.4f, -22.2f, -6.7f, -32f)
                lineTo(608f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -50.7f)
                lineToRelative(-48f, 48f)
                close()
            }
        }.build()
        return _MarsDouble!!
    }

@Suppress("ObjectPropertyName")
private var _MarsDouble: ImageVector? = null
