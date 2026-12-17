package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.CirclePlay: ImageVector
    get() {
        if (_CirclePlay != null) {
            return _CirclePlay!!
        }
        _CirclePlay = ImageVector.Builder(
            name = "CirclePlay",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 48f)
                arcToRelative(208f, 208f, 0f, true, true, 0f, 416f)
                arcToRelative(208f, 208f, 0f, true, true, 0f, -416f)
                close()
                moveToRelative(0f, 464f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveTo(212.5f, 147.5f)
                curveToRelative(-7.4f, -4.5f, -16.7f, -4.7f, -24.3f, -0.5f)
                reflectiveCurveTo(176f, 159.3f, 176f, 168f)
                lineToRelative(0f, 176f)
                curveToRelative(0f, 8.7f, 4.7f, 16.7f, 12.3f, 20.9f)
                reflectiveCurveToRelative(16.8f, 4.1f, 24.3f, -0.5f)
                lineToRelative(144f, -88f)
                curveToRelative(7.1f, -4.4f, 11.5f, -12.1f, 11.5f, -20.5f)
                reflectiveCurveToRelative(-4.4f, -16.1f, -11.5f, -20.5f)
                lineToRelative(-144f, -88f)
                close()
                moveTo(298f, 256f)
                lineToRelative(-74f, 45.2f)
                lineToRelative(0f, -90.4f)
                lineToRelative(74f, 45.2f)
                close()
            }
        }.build()
        return _CirclePlay!!
    }

@Suppress("ObjectPropertyName")
private var _CirclePlay: ImageVector? = null
