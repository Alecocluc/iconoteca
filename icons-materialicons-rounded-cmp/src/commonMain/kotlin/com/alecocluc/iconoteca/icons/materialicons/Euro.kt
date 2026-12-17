package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Euro: ImageVector
    get() {
        if (_Euro != null) {
            return _Euro!!
        }
        _Euro = ImageVector.Builder(
            name = "Euro",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 18.5f)
                arcTo(6.48f, 6.48f, 0f, false, true, 9.24f, 15f)
                horizontalLineToRelative(5.14f)
                curveToRelative(0.38f, 0f, 0.73f, -0.21f, 0.89f, -0.55f)
                curveToRelative(0.33f, -0.66f, -0.15f, -1.45f, -0.89f, -1.45f)
                horizontalLineToRelative(-5.8f)
                curveToRelative(-0.05f, -0.33f, -0.08f, -0.66f, -0.08f, -1f)
                reflectiveCurveToRelative(0.03f, -0.67f, 0.08f, -1f)
                horizontalLineToRelative(5.8f)
                curveToRelative(0.38f, 0f, 0.73f, -0.21f, 0.89f, -0.55f)
                arcTo(0.994f, 0.994f, 0f, false, false, 14.38f, 9f)
                horizontalLineTo(9.24f)
                arcTo(6.491f, 6.491f, 0f, false, true, 15f, 5.5f)
                curveToRelative(1.25f, 0f, 2.42f, 0.36f, 3.42f, 0.97f)
                curveToRelative(0.5f, 0.31f, 1.15f, 0.26f, 1.57f, -0.16f)
                curveToRelative(0.58f, -0.58f, 0.45f, -1.53f, -0.25f, -1.96f)
                arcTo(9.034f, 9.034f, 0f, false, false, 15f, 3f)
                curveToRelative(-3.92f, 0f, -7.24f, 2.51f, -8.48f, 6f)
                horizontalLineToRelative(-2.9f)
                curveToRelative(-0.38f, 0f, -0.73f, 0.21f, -0.9f, 0.55f)
                curveToRelative(-0.33f, 0.67f, 0.15f, 1.45f, 0.9f, 1.45f)
                horizontalLineToRelative(2.44f)
                arcToRelative(8.262f, 8.262f, 0f, false, false, 0f, 2f)
                horizontalLineTo(3.62f)
                curveToRelative(-0.38f, 0f, -0.73f, 0.21f, -0.89f, 0.55f)
                curveToRelative(-0.34f, 0.67f, 0.14f, 1.45f, 0.89f, 1.45f)
                horizontalLineToRelative(2.9f)
                curveToRelative(1.24f, 3.49f, 4.56f, 6f, 8.48f, 6f)
                curveToRelative(1.74f, 0f, 3.36f, -0.49f, 4.74f, -1.35f)
                curveToRelative(0.69f, -0.43f, 0.82f, -1.39f, 0.24f, -1.97f)
                curveToRelative(-0.42f, -0.42f, -1.07f, -0.47f, -1.57f, -0.15f)
                curveToRelative(-0.99f, 0.62f, -2.15f, 0.97f, -3.41f, 0.97f)
                close()
            }
        }.build()
        return _Euro!!
    }

@Suppress("ObjectPropertyName")
private var _Euro: ImageVector? = null
