package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.AngleDoubleRight: ImageVector
    get() {
        if (_AngleDoubleRight != null) {
            return _AngleDoubleRight!!
        }
        _AngleDoubleRight = ImageVector.Builder(
            name = "AngleDoubleRight",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(439.1f, 278.6f)
                curveToRelative(12.5f, -12.5f, 12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(-160f, -160f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, 32.8f, 0f, 45.3f)
                lineTo(371.2f, 256f)
                lineTo(233.9f, 393.4f)
                curveToRelative(-12.5f, 12.5f, -12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(32.8f, 12.5f, 45.3f, 0f)
                lineToRelative(160f, -160f)
                close()
                moveToRelative(-352f, 160f)
                lineToRelative(160f, -160f)
                curveToRelative(12.5f, -12.5f, 12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(-160f, -160f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, 32.8f, 0f, 45.3f)
                lineTo(179.2f, 256f)
                lineTo(41.9f, 393.4f)
                curveToRelative(-12.5f, 12.5f, -12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(32.8f, 12.5f, 45.3f, 0f)
                close()
            }
        }.build()
        return _AngleDoubleRight!!
    }

@Suppress("ObjectPropertyName")
private var _AngleDoubleRight: ImageVector? = null
