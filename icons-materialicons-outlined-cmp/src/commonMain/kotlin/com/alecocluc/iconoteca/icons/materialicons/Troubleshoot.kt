package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Troubleshoot: ImageVector
    get() {
        if (_Troubleshoot != null) {
            return _Troubleshoot!!
        }
        _Troubleshoot = ImageVector.Builder(
            name = "Troubleshoot",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22f, 20.59f)
                lineToRelative(-4.69f, -4.69f)
                arcTo(7.902f, 7.902f, 0f, false, false, 19f, 11f)
                curveToRelative(0f, -4.42f, -3.58f, -8f, -8f, -8f)
                curveToRelative(-4.08f, 0f, -7.44f, 3.05f, -7.93f, 7f)
                horizontalLineToRelative(2.02f)
                curveTo(5.57f, 7.17f, 8.03f, 5f, 11f, 5f)
                curveToRelative(3.31f, 0f, 6f, 2.69f, 6f, 6f)
                reflectiveCurveToRelative(-2.69f, 6f, -6f, 6f)
                curveToRelative(-2.42f, 0f, -4.5f, -1.44f, -5.45f, -3.5f)
                horizontalLineTo(3.4f)
                curveTo(4.45f, 16.69f, 7.46f, 19f, 11f, 19f)
                curveToRelative(1.85f, 0f, 3.55f, -0.63f, 4.9f, -1.69f)
                lineTo(20.59f, 22f)
                lineTo(22f, 20.59f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.43f, 9.69f)
                lineTo(9.65f, 15f)
                horizontalLineToRelative(1.64f)
                lineToRelative(1.26f, -3.78f)
                lineToRelative(0.95f, 2.28f)
                horizontalLineToRelative(2f)
                verticalLineTo(12f)
                horizontalLineToRelative(-1f)
                lineToRelative(-1.25f, -3f)
                horizontalLineToRelative(-1.54f)
                lineToRelative(-1.12f, 3.37f)
                lineTo(9.35f, 7f)
                horizontalLineTo(7.7f)
                lineToRelative(-1.25f, 4f)
                horizontalLineTo(1f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(6.55f)
                close()
            }
        }.build()
        return _Troubleshoot!!
    }

@Suppress("ObjectPropertyName")
private var _Troubleshoot: ImageVector? = null
