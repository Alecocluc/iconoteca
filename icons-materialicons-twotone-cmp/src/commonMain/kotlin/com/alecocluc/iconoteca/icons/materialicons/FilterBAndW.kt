package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FilterBAndW: ImageVector
    get() {
        if (_FilterBAndW != null) {
            return _FilterBAndW!!
        }
        _FilterBAndW = ImageVector.Builder(
            name = "FilterBAndW",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(19f, 5f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(6f)
                lineToRelative(7f, 8f)
                close()
                moveToRelative(-7f, 14f)
                verticalLineToRelative(-8f)
                lineToRelative(-7f, 8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 19f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                close()
                moveToRelative(-9f, 0f)
                horizontalLineTo(5f)
                lineToRelative(7f, -8f)
                verticalLineTo(5f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(14f)
                lineToRelative(-7f, -8f)
                verticalLineToRelative(8f)
                close()
            }
        }.build()
        return _FilterBAndW!!
    }

@Suppress("ObjectPropertyName")
private var _FilterBAndW: ImageVector? = null
