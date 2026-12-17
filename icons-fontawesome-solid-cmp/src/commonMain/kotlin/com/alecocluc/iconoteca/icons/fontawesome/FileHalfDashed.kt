package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FileHalfDashed: ImageVector
    get() {
        if (_FileHalfDashed != null) {
            return _FileHalfDashed!!
        }
        _FileHalfDashed = ImageVector.Builder(
            name = "FileHalfDashed",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 512f)
                curveToRelative(-29.8f, 0f, -54.8f, -20.4f, -61.9f, -48f)
                lineToRelative(61.9f, 0f)
                lineToRelative(0f, 48f)
                close()
                moveToRelative(104f, 0f)
                lineToRelative(-56f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(56f, 0f)
                lineToRelative(0f, 48f)
                close()
                moveToRelative(104f, 0f)
                lineToRelative(-56f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(56f, 0f)
                lineToRelative(0f, 48f)
                close()
                moveToRelative(109.9f, -48f)
                curveToRelative(-7.1f, 27.6f, -32.1f, 48f, -61.9f, 48f)
                lineToRelative(0f, -48f)
                lineToRelative(61.9f, 0f)
                close()
                moveTo(48f, 416f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, 48f)
                close()
                moveToRelative(336f, 0f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, 48f)
                close()
                moveTo(213.5f, 0f)
                curveToRelative(17f, 0f, 33.2f, 6.8f, 45.2f, 18.8f)
                lineTo(365.3f, 125.2f)
                curveToRelative(12f, 12f, 18.7f, 28.3f, 18.7f, 45.2f)
                lineTo(384f, 320f)
                lineTo(0f, 320f)
                lineTo(0f, 64f)
                curveTo(0f, 28.7f, 28.7f, 0f, 64f, 0f)
                lineTo(213.5f, 0f)
                close()
                moveTo(208f, 152f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(93.5f, 0f)
                lineToRelative(-117.5f, -117.5f)
                lineToRelative(0f, 93.5f)
                close()
            }
        }.build()
        return _FileHalfDashed!!
    }

@Suppress("ObjectPropertyName")
private var _FileHalfDashed: ImageVector? = null
