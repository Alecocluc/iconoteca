package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.QueryStats: ImageVector
    get() {
        if (_QueryStats != null) {
            return _QueryStats!!
        }
        _QueryStats = ImageVector.Builder(
            name = "QueryStats",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.88f, 18.47f)
                curveToRelative(0.44f, -0.7f, 0.7f, -1.51f, 0.7f, -2.39f)
                curveToRelative(0f, -2.49f, -2.01f, -4.5f, -4.5f, -4.5f)
                reflectiveCurveToRelative(-4.5f, 2.01f, -4.5f, 4.5f)
                reflectiveCurveToRelative(2.01f, 4.5f, 4.49f, 4.5f)
                curveToRelative(0.88f, 0f, 1.7f, -0.26f, 2.39f, -0.7f)
                lineTo(21.58f, 23f)
                lineTo(23f, 21.58f)
                lineToRelative(-3.12f, -3.11f)
                close()
                moveToRelative(-3.8f, 0.11f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
                moveToRelative(-0.36f, -8.5f)
                curveToRelative(-0.74f, 0.02f, -1.45f, 0.18f, -2.1f, 0.45f)
                lineToRelative(-0.55f, -0.83f)
                lineToRelative(-3.8f, 6.18f)
                lineToRelative(-3.01f, -3.52f)
                lineToRelative(-3.63f, 5.81f)
                lineTo(1f, 17f)
                lineToRelative(5f, -8f)
                lineToRelative(3f, 3.5f)
                lineTo(13f, 6f)
                lineToRelative(2.72f, 4.08f)
                close()
                moveToRelative(2.59f, 0.5f)
                curveToRelative(-0.64f, -0.28f, -1.33f, -0.45f, -2.05f, -0.49f)
                lineTo(21.38f, 2f)
                lineTo(23f, 3.18f)
                lineToRelative(-4.69f, 7.4f)
                close()
            }
        }.build()
        return _QueryStats!!
    }

@Suppress("ObjectPropertyName")
private var _QueryStats: ImageVector? = null
