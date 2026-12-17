package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.DiagramProject: ImageVector
    get() {
        if (_DiagramProject != null) {
            return _DiagramProject!!
        }
        _DiagramProject = ImageVector.Builder(
            name = "DiagramProject",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 80f)
                curveTo(0f, 53.5f, 21.5f, 32f, 48f, 32f)
                lineToRelative(96f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 16f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                lineToRelative(96f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-96f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -16f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 7.3f, -1.7f, 14.3f, -4.6f, 20.5f)
                lineToRelative(68.6f, 91.5f)
                lineToRelative(80f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-96f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -7.3f, 1.7f, -14.3f, 4.6f, -20.5f)
                lineTo(128f, 224f)
                lineTo(48f, 224f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineTo(0f, 80f)
                close()
            }
        }.build()
        return _DiagramProject!!
    }

@Suppress("ObjectPropertyName")
private var _DiagramProject: ImageVector? = null
