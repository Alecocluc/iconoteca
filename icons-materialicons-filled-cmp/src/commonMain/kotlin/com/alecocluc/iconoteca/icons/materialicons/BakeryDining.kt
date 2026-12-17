package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.BakeryDining: ImageVector
    get() {
        if (_BakeryDining != null) {
            return _BakeryDining!!
        }
        _BakeryDining = ImageVector.Builder(
            name = "BakeryDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.28f, 16.34f)
                lineTo(17.46f, 15f)
                reflectiveCurveToRelative(0.32f, -0.59f, 0.96f, -1.78f)
                arcToRelative(0.944f, 0.944f, 0f, false, true, 1.6f, 0f)
                lineToRelative(0.81f, 1.26f)
                curveToRelative(0.19f, 0.3f, 0.21f, 0.68f, 0.06f, 1f)
                lineToRelative(-0.22f, 0.47f)
                arcToRelative(0.94f, 0.94f, 0f, false, true, -1.39f, 0.39f)
                close()
                moveToRelative(-14.56f, 0f)
                arcToRelative(0.946f, 0.946f, 0f, false, true, -1.39f, -0.38f)
                lineToRelative(-0.23f, -0.47f)
                curveToRelative(-0.15f, -0.32f, -0.13f, -0.7f, 0.06f, -1f)
                lineToRelative(0.81f, -1.26f)
                arcToRelative(0.944f, 0.944f, 0f, false, true, 1.6f, 0f)
                curveToRelative(0.65f, 1.18f, 0.97f, 1.77f, 0.97f, 1.77f)
                lineToRelative(-1.82f, 1.34f)
                close()
                moveToRelative(10.64f, -6.97f)
                curveToRelative(0.09f, -0.68f, 0.73f, -1.06f, 1.27f, -0.75f)
                lineToRelative(1.59f, 0.9f)
                curveToRelative(0.46f, 0.26f, 0.63f, 0.91f, 0.36f, 1.41f)
                lineTo(16.5f, 15f)
                horizontalLineToRelative(-1.8f)
                lineToRelative(0.66f, -5.63f)
                close()
                moveToRelative(-6.73f, 0f)
                lineTo(9.3f, 15f)
                horizontalLineTo(7.5f)
                lineToRelative(-2.09f, -4.08f)
                curveToRelative(-0.27f, -0.5f, -0.1f, -1.15f, 0.36f, -1.41f)
                lineToRelative(1.59f, -0.9f)
                curveToRelative(0.53f, -0.3f, 1.18f, 0.08f, 1.27f, 0.76f)
                close()
                moveTo(13.8f, 15f)
                horizontalLineToRelative(-3.6f)
                lineToRelative(-0.74f, -6.88f)
                curveToRelative(-0.07f, -0.59f, 0.35f, -1.12f, 0.88f, -1.12f)
                horizontalLineToRelative(3.3f)
                curveToRelative(0.53f, 0f, 0.94f, 0.53f, 0.88f, 1.12f)
                lineTo(13.8f, 15f)
                close()
            }
        }.build()
        return _BakeryDining!!
    }

@Suppress("ObjectPropertyName")
private var _BakeryDining: ImageVector? = null
