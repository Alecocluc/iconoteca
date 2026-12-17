package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CodeSimple: ImageVector
    get() {
        if (_CodeSimple != null) {
            return _CodeSimple!!
        }
        _CodeSimple = ImageVector.Builder(
            name = "CodeSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 73f)
                lineTo(34.06f, 128f)
                lineTo(96f, 183f)
                arcTo(12f, 12f, 0f, true, true, 80f, 201f)
                lineTo(8f, 137f)
                arcTo(12f, 12f, 0f, false, true, 8f, 119f)
                lineTo(80f, 55f)
                arcTo(12f, 12f, 0f, false, true, 96f, 73f)
                close()
                moveTo(248f, 119f)
                lineTo(176f, 55f)
                arcTo(12f, 12f, 0f, true, false, 160f, 73f)
                lineToRelative(61.91f, 55f)
                lineTo(160f, 183f)
                arcTo(12f, 12f, 0f, true, false, 176f, 201f)
                lineToRelative(72f, -64f)
                arcTo(12f, 12f, 0f, false, false, 248f, 119f)
                close()
            }
        }.build()
        return _CodeSimple!!
    }

@Suppress("ObjectPropertyName")
private var _CodeSimple: ImageVector? = null
