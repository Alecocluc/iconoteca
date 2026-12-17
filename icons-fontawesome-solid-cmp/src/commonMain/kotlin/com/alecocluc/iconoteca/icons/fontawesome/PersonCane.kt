package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonCane: ImageVector
    get() {
        if (_PersonCane != null) {
            return _PersonCane!!
        }
        _PersonCane = ImageVector.Builder(
            name = "PersonCane",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, -32f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, 112f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, -112f)
                close()
                moveTo(144f, 236.7f)
                lineTo(97.7f, 299.1f)
                curveToRelative(-10.5f, 14.2f, -30.6f, 17.2f, -44.8f, 6.6f)
                reflectiveCurveToRelative(-17.2f, -30.6f, -6.6f, -44.8f)
                lineToRelative(70.5f, -95f)
                curveTo(142f, 132f, 181.7f, 112f, 224f, 112f)
                reflectiveCurveToRelative(82f, 20f, 107.2f, 53.9f)
                lineToRelative(70.5f, 95f)
                curveToRelative(10.5f, 14.2f, 7.6f, 34.2f, -6.6f, 44.8f)
                reflectiveCurveToRelative(-34.2f, 7.6f, -44.8f, -6.6f)
                lineTo(304f, 236.7f)
                lineTo(304f, 512f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -160f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                reflectiveCurveToRelative(-16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -275.3f)
                close()
                moveTo(392f, 384f)
                curveToRelative(-4.4f, 0f, -8f, 3.6f, -8f, 8f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -30.9f, 25.1f, -56f, 56f, -56f)
                reflectiveCurveToRelative(56f, 25.1f, 56f, 56f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -4.4f, -3.6f, -8f, -8f, -8f)
                close()
            }
        }.build()
        return _PersonCane!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCane: ImageVector? = null
