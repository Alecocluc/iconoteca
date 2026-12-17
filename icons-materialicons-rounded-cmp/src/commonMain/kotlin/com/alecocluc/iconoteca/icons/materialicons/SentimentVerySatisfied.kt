package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SentimentVerySatisfied: ImageVector
    get() {
        if (_SentimentVerySatisfied != null) {
            return _SentimentVerySatisfied!!
        }
        _SentimentVerySatisfied = ImageVector.Builder(
            name = "SentimentVerySatisfied",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.88f, 9.94f)
                lineToRelative(0.53f, 0.53f)
                curveToRelative(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0f)
                curveToRelative(0.29f, -0.29f, 0.29f, -0.77f, 0f, -1.06f)
                lineToRelative(-0.88f, -0.88f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-0.89f, 0.88f)
                curveToRelative(-0.29f, 0.29f, -0.29f, 0.77f, 0f, 1.06f)
                curveToRelative(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0f)
                lineToRelative(0.53f, -0.53f)
                close()
                moveTo(12f, 17.5f)
                curveToRelative(2.03f, 0f, 3.8f, -1.11f, 4.75f, -2.75f)
                arcToRelative(0.503f, 0.503f, 0f, false, false, -0.44f, -0.75f)
                horizontalLineTo(7.69f)
                curveToRelative(-0.38f, 0f, -0.63f, 0.42f, -0.44f, 0.75f)
                arcTo(5.489f, 5.489f, 0f, false, false, 12f, 17.5f)
                close()
                moveToRelative(1.53f, -7.03f)
                curveToRelative(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0f)
                lineToRelative(0.53f, -0.53f)
                lineToRelative(0.53f, 0.53f)
                curveToRelative(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0f)
                curveToRelative(0.29f, -0.29f, 0.29f, -0.77f, 0f, -1.06f)
                lineToRelative(-0.88f, -0.88f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-0.88f, 0.88f)
                curveToRelative(-0.3f, 0.29f, -0.3f, 0.77f, -0.01f, 1.06f)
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
            }
        }.build()
        return _SentimentVerySatisfied!!
    }

@Suppress("ObjectPropertyName")
private var _SentimentVerySatisfied: ImageVector? = null
