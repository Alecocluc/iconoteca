package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ChildDress: ImageVector
    get() {
        if (_ChildDress != null) {
            return _ChildDress!!
        }
        _ChildDress = ImageVector.Builder(
            name = "ChildDress",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 64f)
                arcTo(64f, 64f, 0f, true, false, 96f, 64f)
                arcTo(64f, 64f, 0f, true, false, 224f, 64f)
                close()
                moveTo(88f, 400f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -80f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -80f)
                lineToRelative(17.8f, 0f)
                curveToRelative(10.9f, 0f, 18.6f, -10.7f, 15.2f, -21.1f)
                lineToRelative(-31.1f, -93.4f)
                lineToRelative(28.7f, 37.8f)
                curveToRelative(10.7f, 14.1f, 30.8f, 16.8f, 44.8f, 6.2f)
                reflectiveCurveToRelative(16.8f, -30.7f, 6.2f, -44.8f)
                lineTo(254.6f, 207f)
                curveToRelative(-22.4f, -29.6f, -57.5f, -47f, -94.6f, -47f)
                reflectiveCurveToRelative(-72.2f, 17.4f, -94.6f, 47f)
                lineTo(6.5f, 284.7f)
                curveToRelative(-10.7f, 14.1f, -7.9f, 34.2f, 6.2f, 44.8f)
                reflectiveCurveToRelative(34.2f, 7.9f, 44.8f, -6.2f)
                lineTo(86.2f, 285.5f)
                lineTo(55f, 378.9f)
                curveTo(51.6f, 389.3f, 59.3f, 400f, 70.2f, 400f)
                lineTo(88f, 400f)
                close()
            }
        }.build()
        return _ChildDress!!
    }

@Suppress("ObjectPropertyName")
private var _ChildDress: ImageVector? = null
