package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.SentimentDissatisfied: ImageVector
    get() {
        if (_SentimentDissatisfied != null) {
            return _SentimentDissatisfied!!
        }
        _SentimentDissatisfied = ImageVector.Builder(
            name = "SentimentDissatisfied",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 9.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 9.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.99f, 2f)
                curveTo(6.47f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.47f, 10f, 9.99f, 10f)
                curveTo(17.52f, 22f, 22f, 17.52f, 22f, 12f)
                reflectiveCurveTo(17.52f, 2f, 11.99f, 2f)
                close()
                moveTo(12f, 20f)
                curveToRelative(-4.42f, 0f, -8f, -3.58f, -8f, -8f)
                reflectiveCurveToRelative(3.58f, -8f, 8f, -8f)
                reflectiveCurveToRelative(8f, 3.58f, 8f, 8f)
                reflectiveCurveToRelative(-3.58f, 8f, -8f, 8f)
                close()
                moveToRelative(0f, -3.5f)
                curveToRelative(0.73f, 0f, 1.39f, 0.19f, 1.97f, 0.53f)
                curveToRelative(0.12f, -0.14f, 0.86f, -0.98f, 1.01f, -1.14f)
                arcTo(5.39f, 5.39f, 0f, false, false, 12f, 15f)
                curveToRelative(-1.11f, 0f, -2.13f, 0.33f, -2.99f, 0.88f)
                curveToRelative(0.97f, 1.09f, 0.01f, 0.02f, 1.01f, 1.14f)
                curveToRelative(0.59f, -0.33f, 1.25f, -0.52f, 1.98f, -0.52f)
                close()
            }
        }.build()
        return _SentimentDissatisfied!!
    }

@Suppress("ObjectPropertyName")
private var _SentimentDissatisfied: ImageVector? = null
