package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.TableBar: ImageVector
    get() {
        if (_TableBar != null) {
            return _TableBar!!
        }
        _TableBar = ImageVector.Builder(
            name = "TableBar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 7.5f)
                curveTo(22f, 5.57f, 17.52f, 4f, 12f, 4f)
                reflectiveCurveTo(2f, 5.57f, 2f, 7.5f)
                curveToRelative(0f, 1.81f, 3.95f, 3.31f, 9f, 3.48f)
                verticalLineTo(15f)
                horizontalLineTo(9.35f)
                curveToRelative(-0.82f, 0f, -1.55f, 0.5f, -1.86f, 1.26f)
                lineToRelative(-0.99f, 2.47f)
                curveToRelative(-0.23f, 0.61f, 0.21f, 1.27f, 0.87f, 1.27f)
                curveToRelative(0.38f, 0f, 0.72f, -0.23f, 0.86f, -0.58f)
                lineTo(9.2f, 17f)
                horizontalLineToRelative(5.6f)
                lineToRelative(0.97f, 2.42f)
                curveToRelative(0.14f, 0.35f, 0.48f, 0.58f, 0.86f, 0.58f)
                curveToRelative(0.66f, 0f, 1.11f, -0.66f, 0.86f, -1.27f)
                lineToRelative(-0.99f, -2.47f)
                curveToRelative(-0.3f, -0.76f, -1.04f, -1.26f, -1.85f, -1.26f)
                horizontalLineTo(13f)
                verticalLineToRelative(-4.02f)
                curveToRelative(5.05f, -0.17f, 9f, -1.67f, 9f, -3.48f)
                close()
            }
        }.build()
        return _TableBar!!
    }

@Suppress("ObjectPropertyName")
private var _TableBar: ImageVector? = null
