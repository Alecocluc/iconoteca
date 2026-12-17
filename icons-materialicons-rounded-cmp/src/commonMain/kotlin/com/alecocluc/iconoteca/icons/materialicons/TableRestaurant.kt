package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.TableRestaurant: ImageVector
    get() {
        if (_TableRestaurant != null) {
            return _TableRestaurant!!
        }
        _TableRestaurant = ImageVector.Builder(
            name = "TableRestaurant",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.96f, 9.73f)
                lineToRelative(-1.43f, -5f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -0.96f, -0.73f)
                horizontalLineTo(4.43f)
                curveToRelative(-0.45f, 0f, -0.84f, 0.3f, -0.96f, 0.73f)
                lineToRelative(-1.43f, 5f)
                curveToRelative(-0.18f, 0.63f, 0.3f, 1.27f, 0.96f, 1.27f)
                horizontalLineToRelative(2.2f)
                lineToRelative(-1.05f, 7.88f)
                arcToRelative(0.989f, 0.989f, 0f, true, false, 1.96f, 0.26f)
                lineTo(6.67f, 15f)
                horizontalLineToRelative(10.67f)
                lineToRelative(0.55f, 4.14f)
                arcToRelative(1f, 1f, 0f, false, false, 0.98f, 0.86f)
                curveToRelative(0.6f, 0f, 1.06f, -0.53f, 0.98f, -1.12f)
                lineTo(18.8f, 11f)
                horizontalLineTo(21f)
                curveToRelative(0.66f, 0f, 1.14f, -0.64f, 0.96f, -1.27f)
                close()
                moveTo(6.93f, 13f)
                lineToRelative(0.27f, -2f)
                horizontalLineToRelative(9.6f)
                lineToRelative(0.27f, 2f)
                horizontalLineTo(6.93f)
                close()
            }
        }.build()
        return _TableRestaurant!!
    }

@Suppress("ObjectPropertyName")
private var _TableRestaurant: ImageVector? = null
