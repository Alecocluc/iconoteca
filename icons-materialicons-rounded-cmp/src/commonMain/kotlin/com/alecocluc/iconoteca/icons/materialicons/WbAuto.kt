package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.WbAuto: ImageVector
    get() {
        if (_WbAuto != null) {
            return _WbAuto!!
        }
        _WbAuto = ImageVector.Builder(
            name = "WbAuto",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.85f, 12.65f)
                horizontalLineToRelative(2.3f)
                lineTo(8f, 9f)
                close()
                moveTo(22.72f, 7f)
                curveToRelative(-0.42f, 0f, -0.77f, 0.3f, -0.85f, 0.7f)
                lineToRelative(-1.07f, 5.59f)
                lineToRelative(-1.31f, -5.51f)
                curveToRelative(-0.11f, -0.46f, -0.52f, -0.78f, -0.99f, -0.78f)
                reflectiveCurveToRelative(-0.88f, 0.32f, -0.98f, 0.78f)
                lineToRelative(-1.31f, 5.51f)
                lineToRelative(-1.07f, -5.59f)
                curveToRelative(-0.08f, -0.4f, -0.44f, -0.7f, -0.85f, -0.7f)
                curveToRelative(-0.01f, 0f, -0.03f, 0.01f, -0.04f, 0.01f)
                arcTo(7.998f, 7.998f, 0f, false, false, 0f, 12f)
                curveToRelative(0f, 4.42f, 3.58f, 8f, 8f, 8f)
                curveToRelative(3.17f, 0f, 5.9f, -1.85f, 7.2f, -4.52f)
                arcToRelative(1.104f, 1.104f, 0f, false, false, 2.01f, -0.32f)
                lineTo(18.5f, 9.9f)
                lineToRelative(1.29f, 5.26f)
                curveToRelative(0.12f, 0.49f, 0.57f, 0.84f, 1.07f, 0.84f)
                curveToRelative(0.52f, 0f, 0.96f, -0.36f, 1.08f, -0.86f)
                lineToRelative(1.61f, -7.08f)
                arcTo(0.859f, 0.859f, 0f, false, false, 22.72f, 7f)
                close()
                moveToRelative(-11.79f, 9f)
                curveToRelative(-0.38f, 0f, -0.72f, -0.24f, -0.84f, -0.6f)
                lineTo(9.6f, 14f)
                horizontalLineTo(6.4f)
                lineToRelative(-0.49f, 1.4f)
                curveToRelative(-0.13f, 0.36f, -0.46f, 0.6f, -0.84f, 0.6f)
                arcToRelative(0.888f, 0.888f, 0f, false, true, -0.84f, -1.19f)
                lineToRelative(2.44f, -6.86f)
                curveTo(6.87f, 7.38f, 7.4f, 7f, 8f, 7f)
                reflectiveCurveToRelative(1.13f, 0.38f, 1.34f, 0.94f)
                lineToRelative(2.44f, 6.86f)
                curveToRelative(0.2f, 0.59f, -0.23f, 1.2f, -0.85f, 1.2f)
                close()
            }
        }.build()
        return _WbAuto!!
    }

@Suppress("ObjectPropertyName")
private var _WbAuto: ImageVector? = null
