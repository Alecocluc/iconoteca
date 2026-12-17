package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Kitesurfing: ImageVector
    get() {
        if (_Kitesurfing != null) {
            return _Kitesurfing!!
        }
        _Kitesurfing = ImageVector.Builder(
            name = "Kitesurfing",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
                moveToRelative(14.06f, -2f)
                horizontalLineToRelative(-2.12f)
                lineTo(15.5f, 3.44f)
                lineToRelative(1.06f, 1.06f)
                lineToRelative(3.5f, -3.5f)
                close()
                moveTo(22f, 23f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-1f)
                curveToRelative(-1.04f, 0f, -2.08f, -0.35f, -3f, -1f)
                curveToRelative(-1.83f, 1.3f, -4.17f, 1.3f, -6f, 0f)
                curveToRelative(-1.83f, 1.3f, -4.17f, 1.3f, -6f, 0f)
                curveToRelative(-0.91f, 0.65f, -1.96f, 1f, -3f, 1f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                curveToRelative(1.03f, 0f, 2.05f, -0.25f, 3f, -0.75f)
                curveToRelative(1.89f, 1f, 4.11f, 1f, 6f, 0f)
                curveToRelative(1.89f, 1f, 4.11f, 1f, 6f, 0f)
                curveToRelative(0.95f, 0.5f, 1.97f, 0.75f, 3f, 0.75f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(-1f, -9.72f)
                curveToRelative(0f, 1.44f, -2.19f, 3.62f, -5.04f, 5.58f)
                curveToRelative(-0.31f, 0.09f, -0.63f, 0.14f, -0.96f, 0.14f)
                curveToRelative(-1.2f, 0f, -2.27f, -0.66f, -3f, -1.5f)
                curveToRelative(-0.73f, 0.84f, -1.8f, 1.5f, -3f, 1.5f)
                curveToRelative(-0.94f, 0f, -1.81f, -0.41f, -2.49f, -0.99f)
                curveToRelative(0.46f, -0.39f, 0.96f, -0.78f, 1.49f, -1.17f)
                lineToRelative(-1.55f, -2.97f)
                arcTo(4.06f, 4.06f, 0f, false, true, 6f, 12f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3f)
                curveToRelative(1.38f, 0f, 2.63f, -0.56f, 3.54f, -1.46f)
                lineToRelative(1.41f, 1.41f)
                arcTo(7.018f, 7.018f, 0f, false, true, 11f, 8f)
                horizontalLineTo(9.6f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(2.8f)
                lineToRelative(1.69f, 1.88f)
                curveToRelative(1.95f, -0.84f, 3.77f, -1.38f, 5.06f, -1.38f)
                curveToRelative(0.84f, 0f, 1.85f, 0.25f, 1.85f, 1.28f)
                close()
                moveToRelative(-8.8f, 0.99f)
                lineToRelative(-0.7f, -0.77f)
                lineToRelative(-2.5f, 0.1f)
                lineToRelative(0.83f, 2.01f)
                curveToRelative(0.59f, -0.38f, 1.81f, -1.06f, 2.37f, -1.34f)
                close()
            }
        }.build()
        return _Kitesurfing!!
    }

@Suppress("ObjectPropertyName")
private var _Kitesurfing: ImageVector? = null
