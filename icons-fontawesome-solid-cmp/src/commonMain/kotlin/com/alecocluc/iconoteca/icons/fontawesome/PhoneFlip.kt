package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PhoneFlip: ImageVector
    get() {
        if (_PhoneFlip != null) {
            return _PhoneFlip!!
        }
        _PhoneFlip = ImageVector.Builder(
            name = "PhoneFlip",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(351.8f, 25f)
                curveToRelative(7.8f, -18.8f, 28.4f, -28.9f, 48.1f, -23.5f)
                lineToRelative(5.5f, 1.5f)
                curveToRelative(64.6f, 17.6f, 119.8f, 80.2f, 103.7f, 156.4f)
                curveToRelative(-37.1f, 175f, -174.8f, 312.7f, -349.8f, 349.8f)
                curveToRelative(-76.3f, 16.2f, -138.8f, -39.1f, -156.4f, -103.7f)
                lineToRelative(-1.5f, -5.5f)
                curveToRelative(-5.4f, -19.7f, 4.7f, -40.3f, 23.5f, -48.1f)
                lineToRelative(97.3f, -40.5f)
                curveToRelative(16.5f, -6.9f, 35.6f, -2.1f, 47f, 11.8f)
                lineToRelative(38.6f, 47.2f)
                curveToRelative(70.3f, -34.9f, 126.8f, -93.3f, 159.3f, -164.9f)
                lineToRelative(-44.1f, -36.1f)
                curveToRelative(-13.9f, -11.3f, -18.6f, -30.4f, -11.8f, -47f)
                lineTo(351.8f, 25f)
                close()
            }
        }.build()
        return _PhoneFlip!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneFlip: ImageVector? = null
