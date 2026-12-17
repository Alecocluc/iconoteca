package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SkullCrossbones: ImageVector
    get() {
        if (_SkullCrossbones != null) {
            return _SkullCrossbones!!
        }
        _SkullCrossbones = ImageVector.Builder(
            name = "SkullCrossbones",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 144f)
                curveTo(384f, 64.5f, 312.4f, 0f, 224f, 0f)
                reflectiveCurveTo(64f, 64.5f, 64f, 144f)
                curveToRelative(0f, 47.1f, 25.1f, 88.9f, 64f, 115.2f)
                lineToRelative(0f, 28.8f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(128f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -28.8f)
                curveToRelative(38.9f, -26.3f, 64f, -68.1f, 64f, -115.2f)
                close()
                moveTo(160f, 128f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
                moveToRelative(96f, 32f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveTo(445.5f, 339.7f)
                curveToRelative(-6.8f, -16.3f, -25.5f, -24f, -41.8f, -17.2f)
                lineTo(224f, 397.3f)
                lineTo(44.3f, 322.5f)
                curveToRelative(-16.3f, -6.8f, -35f, 0.9f, -41.8f, 17.2f)
                reflectiveCurveToRelative(0.9f, 35f, 17.2f, 41.8f)
                lineTo(140.8f, 432f)
                lineTo(19.7f, 482.5f)
                curveTo(3.4f, 489.3f, -4.3f, 508f, 2.5f, 524.3f)
                reflectiveCurveToRelative(25.5f, 24f, 41.8f, 17.2f)
                lineTo(224f, 466.7f)
                lineTo(403.7f, 541.5f)
                curveToRelative(16.3f, 6.8f, 35f, -0.9f, 41.8f, -17.2f)
                reflectiveCurveToRelative(-0.9f, -35f, -17.2f, -41.8f)
                lineTo(307.2f, 432f)
                lineTo(428.3f, 381.5f)
                curveToRelative(16.3f, -6.8f, 24f, -25.5f, 17.2f, -41.8f)
                close()
            }
        }.build()
        return _SkullCrossbones!!
    }

@Suppress("ObjectPropertyName")
private var _SkullCrossbones: ImageVector? = null
