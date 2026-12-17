package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SquarePollVertical: ImageVector
    get() {
        if (_SquarePollVertical != null) {
            return _SquarePollVertical!!
        }
        _SquarePollVertical = ImageVector.Builder(
            name = "SquarePollVertical",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
                moveToRelative(56f, 192f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -112f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                close()
                moveToRelative(184f, 88f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -48f)
                close()
                moveTo(224f, 128f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 208f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -208f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                close()
            }
        }.build()
        return _SquarePollVertical!!
    }

@Suppress("ObjectPropertyName")
private var _SquarePollVertical: ImageVector? = null
