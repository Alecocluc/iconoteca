package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TrashCanArrowUp: ImageVector
    get() {
        if (_TrashCanArrowUp != null) {
            return _TrashCanArrowUp!!
        }
        _TrashCanArrowUp = ImageVector.Builder(
            name = "TrashCanArrowUp",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(167.1f, -16f)
                lineToRelative(113.9f, 0f)
                curveToRelative(13.8f, 0f, 26f, 8.8f, 30.4f, 21.9f)
                lineTo(320f, 32f)
                lineTo(416f, 32f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(32f, 96f)
                curveTo(14.3f, 96f, 0f, 81.7f, 0f, 64f)
                reflectiveCurveTo(14.3f, 32f, 32f, 32f)
                lineToRelative(96f, 0f)
                lineToRelative(8.7f, -26.1f)
                curveTo(141.1f, -7.2f, 153.3f, -16f, 167.1f, -16f)
                close()
                moveTo(32f, 144f)
                lineToRelative(384f, 0f)
                lineToRelative(0f, 304f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(96f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -304f)
                close()
                moveToRelative(209f, 79f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                lineToRelative(-72f, 72f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(24.6f, 9.4f, 33.9f, 0f)
                lineToRelative(31f, -31f)
                lineToRelative(0f, 102.1f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -102.1f)
                lineToRelative(31f, 31f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-72f, -72f)
                close()
            }
        }.build()
        return _TrashCanArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _TrashCanArrowUp: ImageVector? = null
