package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.OfflinePin: ImageVector
    get() {
        if (_OfflinePin != null) {
            return _OfflinePin!!
        }
        _OfflinePin = ImageVector.Builder(
            name = "OfflinePin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.5f, 2f, 2f, 6.5f, 2f, 12f)
                reflectiveCurveToRelative(4.5f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.5f, 10f, -10f)
                reflectiveCurveTo(17.5f, 2f, 12f, 2f)
                close()
                moveToRelative(4f, 16f)
                horizontalLineTo(8f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(8f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(-6.41f, -4.71f)
                lineTo(7.7f, 11.4f)
                arcToRelative(0.984f, 0.984f, 0f, false, true, 0f, -1.4f)
                arcToRelative(0.984f, 0.984f, 0f, false, true, 1.4f, 0f)
                lineToRelative(1.2f, 1.2f)
                lineToRelative(4.6f, -4.6f)
                arcToRelative(0.984f, 0.984f, 0f, false, true, 1.4f, 0f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.01f, 0f, 1.4f)
                lineToRelative(-5.29f, 5.29f)
                curveToRelative(-0.39f, 0.39f, -1.03f, 0.39f, -1.42f, 0f)
                close()
            }
        }.build()
        return _OfflinePin!!
    }

@Suppress("ObjectPropertyName")
private var _OfflinePin: ImageVector? = null
