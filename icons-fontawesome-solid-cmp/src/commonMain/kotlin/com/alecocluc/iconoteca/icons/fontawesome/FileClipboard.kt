package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FileClipboard: ImageVector
    get() {
        if (_FileClipboard != null) {
            return _FileClipboard!!
        }
        _FileClipboard = ImageVector.Builder(
            name = "FileClipboard",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 0f)
                curveTo(28.7f, 0f, 0f, 28.7f, 0f, 64f)
                lineTo(0f, 384f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(112f, 0f)
                lineToRelative(0f, -224f)
                curveToRelative(0f, -61.9f, 50.1f, -112f, 112f, -112f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 0f)
                close()
                moveTo(248f, 112f)
                lineToRelative(-144f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(144f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                close()
                moveToRelative(40f, 48f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(160f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -165.5f)
                curveToRelative(0f, -17f, -6.7f, -33.3f, -18.7f, -45.3f)
                lineToRelative(-58.5f, -58.5f)
                curveToRelative(-12f, -12f, -28.3f, -18.7f, -45.3f, -18.7f)
                lineTo(288f, 160f)
                close()
            }
        }.build()
        return _FileClipboard!!
    }

@Suppress("ObjectPropertyName")
private var _FileClipboard: ImageVector? = null
