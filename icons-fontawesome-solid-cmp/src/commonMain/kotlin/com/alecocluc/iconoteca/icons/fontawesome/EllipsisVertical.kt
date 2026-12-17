package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.EllipsisVertical: ImageVector
    get() {
        if (_EllipsisVertical != null) {
            return _EllipsisVertical!!
        }
        _EllipsisVertical = ImageVector.Builder(
            name = "EllipsisVertical",
            defaultWidth = 128.dp,
            defaultHeight = 512.dp,
            viewportWidth = 128f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 144f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, -112f)
                arcToRelative(56f, 56f, 0f, true, true, 0f, 112f)
                close()
                moveToRelative(0f, 224f)
                curveToRelative(30.9f, 0f, 56f, 25.1f, 56f, 56f)
                reflectiveCurveToRelative(-25.1f, 56f, -56f, 56f)
                reflectiveCurveToRelative(-56f, -25.1f, -56f, -56f)
                reflectiveCurveToRelative(25.1f, -56f, 56f, -56f)
                close()
                moveToRelative(56f, -112f)
                curveToRelative(0f, 30.9f, -25.1f, 56f, -56f, 56f)
                reflectiveCurveToRelative(-56f, -25.1f, -56f, -56f)
                reflectiveCurveToRelative(25.1f, -56f, 56f, -56f)
                reflectiveCurveToRelative(56f, 25.1f, 56f, 56f)
                close()
            }
        }.build()
        return _EllipsisVertical!!
    }

@Suppress("ObjectPropertyName")
private var _EllipsisVertical: ImageVector? = null
