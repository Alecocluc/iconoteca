package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Unsorted: ImageVector
    get() {
        if (_Unsorted != null) {
            return _Unsorted!!
        }
        _Unsorted = ImageVector.Builder(
            name = "Unsorted",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.4f, 204.2f)
                curveToRelative(5f, 12f, 16.6f, 19.8f, 29.6f, 19.8f)
                lineToRelative(320f, 0f)
                curveToRelative(12.9f, 0f, 24.6f, -7.8f, 29.6f, -19.8f)
                reflectiveCurveToRelative(2.2f, -25.7f, -6.9f, -34.9f)
                lineToRelative(-160f, -160f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                lineToRelative(-160f, 160f)
                curveToRelative(-9.2f, 9.2f, -11.9f, 22.9f, -6.9f, 34.9f)
                close()
                moveToRelative(0f, 103.5f)
                curveToRelative(-5f, 12f, -2.2f, 25.7f, 6.9f, 34.9f)
                lineToRelative(160f, 160f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                lineToRelative(160f, -160f)
                curveToRelative(9.2f, -9.2f, 11.9f, -22.9f, 6.9f, -34.9f)
                reflectiveCurveTo(364.9f, 288f, 352f, 288f)
                lineTo(32f, 288f)
                curveToRelative(-12.9f, 0f, -24.6f, 7.8f, -29.6f, 19.8f)
                close()
            }
        }.build()
        return _Unsorted!!
    }

@Suppress("ObjectPropertyName")
private var _Unsorted: ImageVector? = null
