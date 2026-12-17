package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BarsProgress: ImageVector
    get() {
        if (_BarsProgress != null) {
            return _BarsProgress!!
        }
        _BarsProgress = ImageVector.Builder(
            name = "BarsProgress",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 160f)
                lineToRelative(96f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, 64f)
                close()
                moveTo(0f, 160f)
                lineTo(0f, 80f)
                curveTo(0f, 53.5f, 21.5f, 32f, 48f, 32f)
                lineToRelative(352f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineTo(48f, 224f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -16f)
                close()
                moveTo(160f, 416f)
                lineToRelative(224f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-224f, 0f)
                lineToRelative(0f, 64f)
                close()
                moveTo(0f, 416f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                lineToRelative(352f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineTo(48f, 480f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -16f)
                close()
            }
        }.build()
        return _BarsProgress!!
    }

@Suppress("ObjectPropertyName")
private var _BarsProgress: ImageVector? = null
