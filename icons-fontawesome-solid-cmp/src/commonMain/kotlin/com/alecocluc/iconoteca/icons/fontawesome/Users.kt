package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Users: ImageVector
    get() {
        if (_Users != null) {
            return _Users!!
        }
        _Users = ImageVector.Builder(
            name = "Users",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 16f)
                arcToRelative(104f, 104f, 0f, true, true, 0f, 208f)
                arcToRelative(104f, 104f, 0f, true, true, 0f, -208f)
                close()
                moveTo(96f, 88f)
                arcToRelative(72f, 72f, 0f, true, true, 0f, 144f)
                arcToRelative(72f, 72f, 0f, true, true, 0f, -144f)
                close()
                moveTo(0f, 416f)
                curveToRelative(0f, -70.7f, 57.3f, -128f, 128f, -128f)
                curveToRelative(12.8f, 0f, 25.2f, 1.9f, 36.9f, 5.4f)
                curveToRelative(-32.9f, 36.8f, -52.9f, 85.4f, -52.9f, 138.6f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 11.4f, 2.4f, 22.2f, 6.7f, 32f)
                lineTo(32f, 480f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -32f)
                close()
                moveToRelative(521.3f, 64f)
                curveToRelative(4.3f, -9.8f, 6.7f, -20.6f, 6.7f, -32f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -53.2f, -20f, -101.8f, -52.9f, -138.6f)
                curveToRelative(11.7f, -3.5f, 24.1f, -5.4f, 36.9f, -5.4f)
                curveToRelative(70.7f, 0f, 128f, 57.3f, 128f, 128f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-86.7f, 0f)
                close()
                moveTo(472f, 160f)
                arcToRelative(72f, 72f, 0f, true, true, 144f, 0f)
                arcToRelative(72f, 72f, 0f, true, true, -144f, 0f)
                close()
                moveTo(160f, 432f)
                curveToRelative(0f, -88.4f, 71.6f, -160f, 160f, -160f)
                reflectiveCurveToRelative(160f, 71.6f, 160f, 160f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-256f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -16f)
                close()
            }
        }.build()
        return _Users!!
    }

@Suppress("ObjectPropertyName")
private var _Users: ImageVector? = null
