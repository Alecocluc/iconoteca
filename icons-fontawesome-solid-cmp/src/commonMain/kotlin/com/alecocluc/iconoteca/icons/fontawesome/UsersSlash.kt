package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UsersSlash: ImageVector
    get() {
        if (_UsersSlash != null) {
            return _UsersSlash!!
        }
        _UsersSlash = ImageVector.Builder(
            name = "UsersSlash",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(73f, -24.9f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveTo(29.7f, -0.3f, 39f, 9.1f)
                lineToRelative(528f, 528f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineTo(321.8f, 224f)
                curveToRelative(56.6f, -1f, 102.2f, -47.2f, 102.2f, -104f)
                curveToRelative(0f, -57.4f, -46.6f, -104f, -104f, -104f)
                curveToRelative(-56.8f, 0f, -103f, 45.6f, -104f, 102.2f)
                lineTo(73f, -24.9f)
                close()
                moveTo(512f, 288f)
                curveToRelative(-17.2f, 0f, -33.7f, 3.4f, -48.7f, 9.6f)
                lineToRelative(170f, 170f)
                curveToRelative(4.2f, -5.4f, 6.7f, -12.2f, 6.7f, -19.6f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -70.7f, -57.3f, -128f, -128f, -128f)
                close()
                moveTo(59.9f, 97.7f)
                curveToRelative(-21.5f, 12.5f, -35.9f, 35.7f, -35.9f, 62.3f)
                curveToRelative(0f, 39.8f, 32.2f, 72f, 72f, 72f)
                curveToRelative(26.6f, 0f, 49.8f, -14.4f, 62.3f, -35.9f)
                lineTo(59.9f, 97.7f)
                close()
                moveTo(250.2f, 288f)
                curveTo(196.8f, 313.9f, 160f, 368.7f, 160f, 432f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(250.2f, 0f)
                lineToRelative(-192f, -192f)
                close()
                moveTo(128f, 288f)
                curveTo(57.3f, 288f, 0f, 345.3f, 0f, 416f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(86.7f, 0f)
                curveToRelative(-4.3f, -9.8f, -6.7f, -20.6f, -6.7f, -32f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -53.2f, 20f, -101.8f, 52.9f, -138.6f)
                curveToRelative(-11.7f, -3.5f, -24.1f, -5.4f, -36.9f, -5.4f)
                close()
                moveTo(616f, 160f)
                arcToRelative(72f, 72f, 0f, true, false, -144f, 0f)
                arcToRelative(72f, 72f, 0f, true, false, 144f, 0f)
                close()
            }
        }.build()
        return _UsersSlash!!
    }

@Suppress("ObjectPropertyName")
private var _UsersSlash: ImageVector? = null
