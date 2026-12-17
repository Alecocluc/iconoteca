package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CircleChevronLeft: ImageVector
    get() {
        if (_CircleChevronLeft != null) {
            return _CircleChevronLeft!!
        }
        _CircleChevronLeft = ImageVector.Builder(
            name = "CircleChevronLeft",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(512f, 256f)
                arcToRelative(256f, 256f, 0f, true, false, -512f, 0f)
                arcToRelative(256f, 256f, 0f, true, false, 512f, 0f)
                close()
                moveTo(271f, 135f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(-87f, 87f)
                lineToRelative(87f, 87f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(-24.6f, 9.4f, -33.9f, 0f)
                lineTo(167f, 273f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                lineTo(271f, 135f)
                close()
            }
        }.build()
        return _CircleChevronLeft!!
    }

@Suppress("ObjectPropertyName")
private var _CircleChevronLeft: ImageVector? = null
