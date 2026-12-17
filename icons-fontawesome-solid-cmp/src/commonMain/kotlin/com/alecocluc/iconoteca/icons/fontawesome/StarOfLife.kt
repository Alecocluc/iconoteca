package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.StarOfLife: ImageVector
    get() {
        if (_StarOfLife != null) {
            return _StarOfLife!!
        }
        _StarOfLife = ImageVector.Builder(
            name = "StarOfLife",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208.5f, 32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 140.9f)
                lineToRelative(122f, -70.4f)
                curveToRelative(15.3f, -8.8f, 34.9f, -3.6f, 43.7f, 11.7f)
                lineToRelative(16f, 27.7f)
                curveToRelative(8.8f, 15.3f, 3.6f, 34.9f, -11.7f, 43.7f)
                lineToRelative(-122f, 70.4f)
                lineToRelative(122f, 70.4f)
                curveToRelative(15.3f, 8.8f, 20.6f, 28.4f, 11.7f, 43.7f)
                lineToRelative(-16f, 27.7f)
                curveToRelative(-8.8f, 15.3f, -28.4f, 20.6f, -43.7f, 11.7f)
                lineToRelative(-122f, -70.4f)
                lineToRelative(0f, 140.9f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -140.9f)
                lineToRelative(-122f, 70.4f)
                curveToRelative(-15.3f, 8.8f, -34.9f, 3.6f, -43.7f, -11.7f)
                lineToRelative(-16f, -27.7f)
                curveToRelative(-8.8f, -15.3f, -3.6f, -34.9f, 11.7f, -43.7f)
                lineToRelative(122f, -70.4f)
                lineToRelative(-122f, -70.4f)
                curveToRelative(-15.3f, -8.8f, -20.5f, -28.4f, -11.7f, -43.7f)
                lineToRelative(16f, -27.7f)
                curveToRelative(8.8f, -15.3f, 28.4f, -20.5f, 43.7f, -11.7f)
                lineToRelative(122f, 70.4f)
                lineToRelative(0f, -140.9f)
                close()
            }
        }.build()
        return _StarOfLife!!
    }

@Suppress("ObjectPropertyName")
private var _StarOfLife: ImageVector? = null
