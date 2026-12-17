package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.FiberSmartRecord: ImageVector
    get() {
        if (_FiberSmartRecord != null) {
            return _FiberSmartRecord!!
        }
        _FiberSmartRecord = ImageVector.Builder(
            name = "FiberSmartRecord",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 12f)
                arcToRelative(8f, 8f, 0f, true, false, 16f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, -16f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 4.26f)
                verticalLineToRelative(2.09f)
                arcToRelative(5.99f, 5.99f, 0f, false, true, 0f, 11.3f)
                verticalLineToRelative(2.09f)
                curveToRelative(3.45f, -0.89f, 6f, -4.01f, 6f, -7.74f)
                reflectiveCurveToRelative(-2.55f, -6.85f, -6f, -7.74f)
                close()
            }
        }.build()
        return _FiberSmartRecord!!
    }

@Suppress("ObjectPropertyName")
private var _FiberSmartRecord: ImageVector? = null
