package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BracketsCurly: ImageVector
    get() {
        if (_BracketsCurly != null) {
            return _BracketsCurly!!
        }
        _BracketsCurly = ImageVector.Builder(
            name = "BracketsCurly",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(54.8f, 119.49f)
                arcTo(35.06f, 35.06f, 0f, false, true, 49.05f, 128f)
                arcToRelative(35.06f, 35.06f, 0f, false, true, 5.75f, 8.51f)
                curveTo(60f, 147.24f, 60f, 159.83f, 60f, 172f)
                curveToRelative(0f, 25.94f, 1.84f, 32f, 20f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                curveToRelative(-19.14f, 0f, -32.2f, -6.9f, -38.8f, -20.51f)
                curveTo(36f, 196.76f, 36f, 184.17f, 36f, 172f)
                curveToRelative(0f, -25.94f, -1.84f, -32f, -20f, -32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                curveToRelative(18.16f, 0f, 20f, -6.06f, 20f, -32f)
                curveToRelative(0f, -12.17f, 0f, -24.76f, 5.2f, -35.49f)
                curveTo(47.8f, 34.9f, 60.86f, 28f, 80f, 28f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                curveToRelative(-18.16f, 0f, -20f, 6.06f, -20f, 32f)
                curveTo(60f, 96.17f, 60f, 108.76f, 54.8f, 119.49f)
                close()
                moveTo(240f, 116f)
                curveToRelative(-18.16f, 0f, -20f, -6.06f, -20f, -32f)
                curveToRelative(0f, -12.17f, 0f, -24.76f, -5.2f, -35.49f)
                curveTo(208.2f, 34.9f, 195.14f, 28f, 176f, 28f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                curveToRelative(18.16f, 0f, 20f, 6.06f, 20f, 32f)
                curveToRelative(0f, 12.17f, 0f, 24.76f, 5.2f, 35.49f)
                arcTo(35.06f, 35.06f, 0f, false, false, 207f, 128f)
                arcToRelative(35.06f, 35.06f, 0f, false, false, -5.75f, 8.51f)
                curveTo(196f, 147.24f, 196f, 159.83f, 196f, 172f)
                curveToRelative(0f, 25.94f, -1.84f, 32f, -20f, 32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                curveToRelative(19.14f, 0f, 32.2f, -6.9f, 38.8f, -20.51f)
                curveTo(220f, 196.76f, 220f, 184.17f, 220f, 172f)
                curveToRelative(0f, -25.94f, 1.84f, -32f, 20f, -32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
        }.build()
        return _BracketsCurly!!
    }

@Suppress("ObjectPropertyName")
private var _BracketsCurly: ImageVector? = null
