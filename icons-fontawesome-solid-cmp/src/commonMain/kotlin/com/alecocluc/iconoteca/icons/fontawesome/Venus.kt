package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Venus: ImageVector
    get() {
        if (_Venus != null) {
            return _Venus!!
        }
        _Venus = ImageVector.Builder(
            name = "Venus",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 176f)
                arcToRelative(112f, 112f, 0f, true, true, 224f, 0f)
                arcToRelative(112f, 112f, 0f, true, true, -224f, 0f)
                close()
                moveTo(223.9f, 349.1f)
                curveTo(305.9f, 334.1f, 368f, 262.3f, 368f, 176f)
                curveTo(368f, 78.8f, 289.2f, 0f, 192f, 0f)
                reflectiveCurveTo(16f, 78.8f, 16f, 176f)
                curveToRelative(0f, 86.3f, 62.1f, 158.1f, 144.1f, 173.1f)
                curveToRelative(-0.1f, 1f, -0.1f, 1.9f, -0.1f, 2.9f)
                lineToRelative(0f, 64f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -1f, 0f, -1.9f, -0.1f, -2.9f)
                close()
            }
        }.build()
        return _Venus!!
    }

@Suppress("ObjectPropertyName")
private var _Venus: ImageVector? = null
