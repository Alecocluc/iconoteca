package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PeopleCarryBox: ImageVector
    get() {
        if (_PeopleCarryBox != null) {
            return _PeopleCarryBox!!
        }
        _PeopleCarryBox = ImageVector.Builder(
            name = "PeopleCarryBox",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, -32f)
                arcTo(56f, 56f, 0f, true, true, 64f, 80f)
                arcTo(56f, 56f, 0f, true, true, 64f, -32f)
                close()
                moveTo(0f, 171.1f)
                curveToRelative(0f, -32.6f, 26.5f, -59.1f, 59.1f, -59.1f)
                curveToRelative(23.5f, 0f, 45.5f, 11.3f, 59.1f, 30.4f)
                lineToRelative(48.7f, 68.2f)
                curveToRelative(5.8f, 8.2f, 15.1f, 13.1f, 25.1f, 13.4f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(128f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 96f)
                curveToRelative(10f, -0.3f, 19.3f, -5.2f, 25.1f, -13.4f)
                lineToRelative(48.7f, -68.2f)
                curveToRelative(13.6f, -19.1f, 35.6f, -30.4f, 59.1f, -30.4f)
                curveToRelative(32.6f, 0f, 59.1f, 26.5f, 59.1f, 59.1f)
                lineTo(576f, 272f)
                curveToRelative(0f, 30.2f, -14.2f, 58.7f, -38.4f, 76.8f)
                lineToRelative(-76.8f, 57.6f)
                curveToRelative(-8.1f, 6f, -12.8f, 15.5f, -12.8f, 25.6f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -30.2f, 14.2f, -58.7f, 38.4f, -76.8f)
                lineToRelative(41.6f, -31.2f)
                lineToRelative(0f, -80.1f)
                lineToRelative(-2.8f, 3.9f)
                curveToRelative(-18f, 25.2f, -47.1f, 40.2f, -78.1f, 40.2f)
                lineTo(352f, 288f)
                curveToRelative(-0.6f, 0f, -1.3f, 0f, -1.9f, -0.1f)
                curveToRelative(-0.6f, 0f, -1.3f, 0.1f, -1.9f, 0.1f)
                lineToRelative(-120.4f, 0f)
                curveToRelative(-0.6f, 0f, -1.3f, 0f, -1.9f, -0.1f)
                curveToRelative(-0.6f, 0f, -1.3f, 0.1f, -1.9f, 0.1f)
                lineToRelative(-31.1f, 0f)
                curveToRelative(-31f, 0f, -60.1f, -15f, -78.1f, -40.2f)
                lineToRelative(-2.8f, -3.9f)
                lineToRelative(0f, 80.1f)
                lineToRelative(41.6f, 31.2f)
                curveTo(177.8f, 373.3f, 192f, 401.8f, 192f, 432f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -10.1f, -4.7f, -19.6f, -12.8f, -25.6f)
                lineTo(38.4f, 348.8f)
                curveTo(14.2f, 330.7f, 0f, 302.2f, 0f, 272f)
                lineTo(0f, 171.1f)
                close()
                moveTo(0f, 379.3f)
                curveToRelative(3.1f, 2.7f, 6.3f, 5.4f, 9.6f, 7.9f)
                lineTo(64f, 428f)
                lineTo(64f, 512f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveTo(0f, 529.7f, 0f, 512f)
                lineTo(0f, 379.3f)
                close()
                moveTo(568f, 24f)
                arcToRelative(56f, 56f, 0f, true, true, -112f, 0f)
                arcToRelative(56f, 56f, 0f, true, true, 112f, 0f)
                close()
                moveToRelative(8f, 488f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -84f)
                lineToRelative(54.4f, -40.8f)
                curveToRelative(3.3f, -2.5f, 6.5f, -5.1f, 9.6f, -7.9f)
                lineTo(576f, 512f)
                close()
            }
        }.build()
        return _PeopleCarryBox!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCarryBox: ImageVector? = null
