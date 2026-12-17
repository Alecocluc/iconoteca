package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.QueryStats: ImageVector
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
                curveToRelative(0.48f, -0.77f, 0.75f, -1.67f, 0.69f, -2.66f)
                curveToRelative(-0.13f, -2.15f, -1.84f, -3.97f, -3.97f, -4.2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -5.02f, 4.47f)
                curveToRelative(0f, 2.49f, 2.01f, 4.5f, 4.49f, 4.5f)
                curveToRelative(0.88f, 0f, 1.7f, -0.26f, 2.39f, -0.7f)
                lineToRelative(2.41f, 2.41f)
                curveToRelative(0.39f, 0.39f, 1.03f, 0.39f, 1.42f, 0f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1.03f, 0f, -1.42f)
                lineToRelative(-2.41f, -2.4f)
                close()
                moveToRelative(-3.8f, 0.11f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
                moveToRelative(-0.36f, -8.5f)
                curveToRelative(-0.74f, 0.02f, -1.45f, 0.18f, -2.1f, 0.45f)
                lineToRelative(-0.55f, -0.83f)
                lineToRelative(-3.08f, 5.01f)
                arcToRelative(1f, 1f, 0f, false, true, -1.61f, 0.13f)
                lineToRelative(-2.12f, -2.47f)
                lineToRelative(-3.06f, 4.9f)
                curveToRelative(-0.31f, 0.49f, -0.97f, 0.62f, -1.44f, 0.28f)
                curveToRelative(-0.42f, -0.31f, -0.54f, -0.89f, -0.26f, -1.34f)
                lineToRelative(3.78f, -6.05f)
                curveToRelative(0.36f, -0.57f, 1.17f, -0.63f, 1.61f, -0.12f)
                lineTo(9f, 12.5f)
                lineToRelative(3.18f, -5.17f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 1.68f, -0.03f)
                lineToRelative(1.86f, 2.78f)
                close()
                moveToRelative(2.59f, 0.5f)
                curveToRelative(-0.64f, -0.28f, -1.33f, -0.45f, -2.05f, -0.49f)
                lineTo(20.8f, 2.9f)
                curveToRelative(0.31f, -0.49f, 0.97f, -0.61f, 1.43f, -0.27f)
                curveToRelative(0.43f, 0.31f, 0.54f, 0.9f, 0.26f, 1.34f)
                lineToRelative(-4.18f, 6.61f)
                close()
            }
        }.build()
        return _QueryStats!!
    }

@Suppress("ObjectPropertyName")
private var _QueryStats: ImageVector? = null
