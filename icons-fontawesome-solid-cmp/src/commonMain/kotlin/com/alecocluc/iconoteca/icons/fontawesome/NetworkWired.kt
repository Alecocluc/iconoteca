package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.NetworkWired: ImageVector
    get() {
        if (_NetworkWired != null) {
            return _NetworkWired!!
        }
        _NetworkWired = ImageVector.Builder(
            name = "NetworkWired",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 88f)
                lineToRelative(80f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(-80f, 0f)
                lineToRelative(0f, -48f)
                close()
                moveToRelative(-8f, -56f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(-224f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(96f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(-16f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(96f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-16f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(192f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(-16f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(96f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-16f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(96f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-224f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(16f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-96f, 0f)
                close()
                moveTo(448f, 376f)
                lineToRelative(8f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(-80f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(72f, 0f)
                close()
                moveToRelative(-256f, 0f)
                lineToRelative(8f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(-80f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(72f, 0f)
                close()
            }
        }.build()
        return _NetworkWired!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkWired: ImageVector? = null
