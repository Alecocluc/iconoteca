package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.AdjustmentsHorizontal: ImageVector
    get() {
        if (_AdjustmentsHorizontal != null) {
            return _AdjustmentsHorizontal!!
        }
        _AdjustmentsHorizontal = ImageVector.Builder(
            name = "AdjustmentsHorizontal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 15f)
                curveToRelative(1.306f, 0f, 2.418f, 0.835f, 2.83f, 2f)
                horizontalLineToRelative(0.17f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineToRelative(-0.171f)
                arcToRelative(3.001f, 3.001f, 0f, false, true, -5.658f, 0f)
                horizontalLineToRelative(-10.171f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(10.173f)
                curveToRelative(0.41f, -1.165f, 1.52f, -2f, 2.827f, -2f)
                moveToRelative(-9f, -6f)
                curveToRelative(1.306f, 0f, 2.418f, 0.835f, 2.83f, 2f)
                horizontalLineToRelative(9.17f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineToRelative(-9.171f)
                arcToRelative(3.001f, 3.001f, 0f, false, true, -5.658f, 0f)
                horizontalLineToRelative(-1.171f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(1.173f)
                curveToRelative(0.41f, -1.165f, 1.52f, -2f, 2.827f, -2f)
                moveToRelative(6f, -6f)
                curveToRelative(1.306f, 0f, 2.418f, 0.835f, 2.83f, 2f)
                horizontalLineToRelative(3.17f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineToRelative(-3.171f)
                arcToRelative(3.001f, 3.001f, 0f, false, true, -5.658f, 0f)
                horizontalLineToRelative(-7.171f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(7.173f)
                curveToRelative(0.41f, -1.165f, 1.52f, -2f, 2.827f, -2f)
            }
        }.build()
        return _AdjustmentsHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _AdjustmentsHorizontal: ImageVector? = null
