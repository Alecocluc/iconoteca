package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.OnlinePrediction: ImageVector
    get() {
        if (_OnlinePrediction != null) {
            return _OnlinePrediction!!
        }
        _OnlinePrediction = ImageVector.Builder(
            name = "OnlinePrediction",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 11.5f)
                curveToRelative(0f, 2f, -2.5f, 3.5f, -2.5f, 5f)
                horizontalLineToRelative(-2f)
                curveToRelative(0f, -1.5f, -2.5f, -3f, -2.5f, -5f)
                curveTo(8.5f, 9.57f, 10.07f, 8f, 12f, 8f)
                reflectiveCurveToRelative(3.5f, 1.57f, 3.5f, 3.5f)
                close()
                moveToRelative(-2.5f, 6f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(9f, -5.5f)
                curveToRelative(0f, -2.46f, -0.89f, -4.71f, -2.36f, -6.45f)
                arcToRelative(0.759f, 0.759f, 0f, false, false, -1.12f, -0.06f)
                curveToRelative(-0.27f, 0.27f, -0.3f, 0.71f, -0.06f, 1f)
                arcTo(8.444f, 8.444f, 0f, false, true, 20.5f, 12f)
                curveToRelative(0f, 2.1f, -0.77f, 4.03f, -2.04f, 5.52f)
                curveToRelative(-0.25f, 0.29f, -0.21f, 0.73f, 0.06f, 1f)
                curveToRelative(0.32f, 0.32f, 0.83f, 0.28f, 1.12f, -0.06f)
                curveToRelative(1.47f, -1.75f, 2.36f, -4f, 2.36f, -6.46f)
                close()
                moveTo(3.5f, 12f)
                curveToRelative(0f, -2.1f, 0.77f, -4.03f, 2.04f, -5.52f)
                curveToRelative(0.25f, -0.29f, 0.21f, -0.73f, -0.06f, -1f)
                arcToRelative(0.767f, 0.767f, 0f, false, false, -1.12f, 0.06f)
                curveTo(2.89f, 7.29f, 2f, 9.54f, 2f, 12f)
                reflectiveCurveToRelative(0.89f, 4.71f, 2.36f, 6.46f)
                curveToRelative(0.29f, 0.34f, 0.8f, 0.38f, 1.12f, 0.06f)
                curveToRelative(0.27f, -0.27f, 0.3f, -0.71f, 0.06f, -1f)
                arcTo(8.49f, 8.49f, 0f, false, true, 3.5f, 12f)
                close()
                moveToRelative(14f, 0f)
                curveToRelative(0f, 1.28f, -0.44f, 2.47f, -1.18f, 3.41f)
                curveToRelative(-0.23f, 0.29f, -0.2f, 0.71f, 0.07f, 0.98f)
                curveToRelative(0.32f, 0.32f, 0.85f, 0.29f, 1.13f, -0.07f)
                arcTo(7.05f, 7.05f, 0f, false, false, 19f, 12f)
                curveToRelative(0f, -1.63f, -0.56f, -3.13f, -1.49f, -4.31f)
                arcToRelative(0.755f, 0.755f, 0f, false, false, -1.13f, -0.07f)
                curveToRelative(-0.26f, 0.26f, -0.3f, 0.68f, -0.07f, 0.98f)
                curveToRelative(0.75f, 0.93f, 1.19f, 2.12f, 1.19f, 3.4f)
                close()
                moveToRelative(-9.88f, 4.38f)
                curveToRelative(0.26f, -0.26f, 0.3f, -0.68f, 0.07f, -0.98f)
                arcTo(5.405f, 5.405f, 0f, false, true, 6.5f, 12f)
                curveToRelative(0f, -1.28f, 0.44f, -2.47f, 1.18f, -3.41f)
                curveToRelative(0.23f, -0.29f, 0.2f, -0.71f, -0.07f, -0.98f)
                arcToRelative(0.76f, 0.76f, 0f, false, false, -1.12f, 0.07f)
                arcTo(6.996f, 6.996f, 0f, false, false, 5f, 12f)
                curveToRelative(0f, 1.63f, 0.56f, 3.13f, 1.49f, 4.32f)
                curveToRelative(0.28f, 0.35f, 0.81f, 0.38f, 1.13f, 0.06f)
                close()
            }
        }.build()
        return _OnlinePrediction!!
    }

@Suppress("ObjectPropertyName")
private var _OnlinePrediction: ImageVector? = null
