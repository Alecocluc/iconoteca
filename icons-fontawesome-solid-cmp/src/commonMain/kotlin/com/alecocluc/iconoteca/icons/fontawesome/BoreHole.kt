package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BoreHole: ImageVector
    get() {
        if (_BoreHole != null) {
            return _BoreHole!!
        }
        _BoreHole = ImageVector.Builder(
            name = "BoreHole",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 232.6f)
                curveToRelative(-19.1f, 11.1f, -32f, 31.7f, -32f, 55.4f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                reflectiveCurveToRelative(64f, -28.7f, 64f, -64f)
                curveToRelative(0f, -23.7f, -12.9f, -44.4f, -32f, -55.4f)
                lineTo(288f, 32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                close()
                moveTo(0f, 384f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -272f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-48f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 61.9f, -50.1f, 112f, -112f, 112f)
                reflectiveCurveTo(144f, 381.9f, 144f, 320f)
                lineToRelative(0f, -144f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-48f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineTo(0f, 384f)
                close()
            }
        }.build()
        return _BoreHole!!
    }

@Suppress("ObjectPropertyName")
private var _BoreHole: ImageVector? = null
