package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BracketsCurly: ImageVector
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
                moveTo(35.89f, 128f)
                curveTo(52f, 136.23f, 52f, 155.64f, 52f, 172f)
                curveToRelative(0f, 24.8f, 1.35f, 40f, 28f, 40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                curveToRelative(-36f, 0f, -36f, -26.61f, -36f, -48f)
                curveToRelative(0f, -24.8f, -1.35f, -40f, -28f, -40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                curveToRelative(26.65f, 0f, 28f, -15.2f, 28f, -40f)
                curveToRelative(0f, -21.39f, 0f, -48f, 36f, -48f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                curveTo(53.35f, 44f, 52f, 59.2f, 52f, 84f)
                curveTo(52f, 100.36f, 52f, 119.77f, 35.89f, 128f)
                close()
                moveTo(240f, 124f)
                curveToRelative(-26.65f, 0f, -28f, -15.2f, -28f, -40f)
                curveToRelative(0f, -21.39f, 0f, -48f, -36f, -48f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                curveToRelative(26.65f, 0f, 28f, 15.2f, 28f, 40f)
                curveToRelative(0f, 16.36f, 0f, 35.77f, 16.11f, 44f)
                curveTo(204f, 136.23f, 204f, 155.64f, 204f, 172f)
                curveToRelative(0f, 24.8f, -1.35f, 40f, -28f, 40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                curveToRelative(36f, 0f, 36f, -26.61f, 36f, -48f)
                curveToRelative(0f, -24.8f, 1.35f, -40f, 28f, -40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _BracketsCurly!!
    }

@Suppress("ObjectPropertyName")
private var _BracketsCurly: ImageVector? = null
