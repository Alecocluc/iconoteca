package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SentimentVeryDissatisfied: ImageVector
    get() {
        if (_SentimentVeryDissatisfied != null) {
            return _SentimentVeryDissatisfied!!
        }
        _SentimentVeryDissatisfied = ImageVector.Builder(
            name = "SentimentVeryDissatisfied",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 13.5f)
                curveToRelative(-2.03f, 0f, -3.8f, 1.11f, -4.75f, 2.75f)
                curveToRelative(-0.19f, 0.33f, 0.06f, 0.75f, 0.44f, 0.75f)
                horizontalLineToRelative(8.62f)
                curveToRelative(0.38f, 0f, 0.63f, -0.42f, 0.44f, -0.75f)
                arcTo(5.489f, 5.489f, 0f, false, false, 12f, 13.5f)
                close()
                moveToRelative(-3.65f, -2.03f)
                lineToRelative(0.53f, -0.53f)
                lineToRelative(0.53f, 0.53f)
                curveToRelative(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0f)
                curveToRelative(0.29f, -0.29f, 0.29f, -0.77f, 0f, -1.06f)
                lineToRelative(-0.53f, -0.53f)
                lineToRelative(0.53f, -0.53f)
                curveToRelative(0.29f, -0.29f, 0.29f, -0.77f, 0f, -1.06f)
                arcToRelative(0.754f, 0.754f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-0.53f, 0.53f)
                lineToRelative(-0.53f, -0.53f)
                arcToRelative(0.754f, 0.754f, 0f, false, false, -1.06f, 0f)
                curveToRelative(-0.29f, 0.29f, -0.29f, 0.77f, 0f, 1.06f)
                lineToRelative(0.53f, 0.53f)
                lineToRelative(-0.53f, 0.53f)
                curveToRelative(-0.29f, 0.29f, -0.29f, 0.77f, 0f, 1.06f)
                curveToRelative(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0f)
                close()
                moveTo(11.99f, 2f)
                curveTo(6.47f, 2f, 2f, 6.47f, 2f, 12f)
                reflectiveCurveToRelative(4.47f, 10f, 9.99f, 10f)
                reflectiveCurveTo(22f, 17.53f, 22f, 12f)
                reflectiveCurveTo(17.52f, 2f, 11.99f, 2f)
                close()
                moveTo(12f, 20f)
                curveToRelative(-4.42f, 0f, -8f, -3.58f, -8f, -8f)
                reflectiveCurveToRelative(3.58f, -8f, 8f, -8f)
                reflectiveCurveToRelative(8f, 3.58f, 8f, 8f)
                reflectiveCurveToRelative(-3.58f, 8f, -8f, 8f)
                close()
                moveToRelative(3.65f, -11.71f)
                lineToRelative(-0.53f, 0.53f)
                lineToRelative(-0.53f, -0.53f)
                arcToRelative(0.754f, 0.754f, 0f, false, false, -1.06f, 0f)
                curveToRelative(-0.29f, 0.29f, -0.29f, 0.77f, 0f, 1.06f)
                lineToRelative(0.53f, 0.53f)
                lineToRelative(-0.53f, 0.53f)
                curveToRelative(-0.29f, 0.29f, -0.29f, 0.77f, 0f, 1.06f)
                curveToRelative(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0f)
                lineToRelative(0.53f, -0.53f)
                lineToRelative(0.53f, 0.53f)
                curveToRelative(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0f)
                curveToRelative(0.29f, -0.29f, 0.29f, -0.77f, 0f, -1.06f)
                lineToRelative(-0.53f, -0.53f)
                lineToRelative(0.53f, -0.53f)
                curveToRelative(0.29f, -0.29f, 0.29f, -0.77f, 0f, -1.06f)
                arcToRelative(0.754f, 0.754f, 0f, false, false, -1.06f, 0f)
                close()
            }
        }.build()
        return _SentimentVeryDissatisfied!!
    }

@Suppress("ObjectPropertyName")
private var _SentimentVeryDissatisfied: ImageVector? = null
