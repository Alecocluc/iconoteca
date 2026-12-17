package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Fireplace: ImageVector
    get() {
        if (_Fireplace != null) {
            return _Fireplace!!
        }
        _Fireplace = ImageVector.Builder(
            name = "Fireplace",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 20f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2.23f)
                curveToRelative(-0.75f, -0.93f, -1.2f, -2.04f, -1.23f, -3f)
                curveToRelative(-0.02f, -0.53f, -0.73f, -4.43f, 6f, -8f)
                curveToRelative(0f, 0f, -0.8f, 2.61f, 2.15f, 4.63f)
                curveToRelative(0.76f, 0.52f, 1.85f, 1.48f, 1.85f, 3.37f)
                curveToRelative(0f, 1.13f, -0.39f, 2.16f, -1.02f, 3f)
                horizontalLineTo(18f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                horizontalLineTo(4f)
                verticalLineToRelative(16f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.01f, 12.46f)
                curveToRelative(-0.15f, 0.42f, -0.15f, 0.82f, -0.08f, 1.28f)
                curveToRelative(0.1f, 0.55f, 0.33f, 1.04f, 0.2f, 1.6f)
                curveToRelative(-0.13f, 0.59f, -0.77f, 1.38f, -1.53f, 1.63f)
                curveToRelative(1.28f, 1.05f, 3.2f, 0.37f, 3.39f, -1.32f)
                curveToRelative(0.17f, -1.54f, -1.44f, -1.98f, -1.98f, -3.19f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 2f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(20f)
                verticalLineTo(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(10f, 16f)
                curveToRelative(-1.58f, 0f, -2.97f, -1.88f, -3f, -3.06f)
                curveToRelative(0f, -0.05f, -0.01f, -0.13f, -0.01f, -0.22f)
                curveToRelative(-0.13f, -1.73f, 1f, -3.2f, 2.47f, -4.37f)
                curveToRelative(0.47f, 1.01f, 1.27f, 2.03f, 2.57f, 2.92f)
                curveToRelative(0.58f, 0.42f, 0.97f, 0.86f, 0.97f, 1.73f)
                curveToRelative(0f, 1.65f, -1.35f, 3f, -3f, 3f)
                close()
                moveToRelative(8f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2.02f)
                arcTo(4.98f, 4.98f, 0f, false, false, 17f, 15f)
                curveToRelative(0f, -1.89f, -1.09f, -2.85f, -1.85f, -3.37f)
                curveTo(12.2f, 9.61f, 13f, 7f, 13f, 7f)
                curveToRelative(-6.73f, 3.57f, -6.02f, 7.47f, -6f, 8f)
                curveToRelative(0.03f, 0.96f, 0.49f, 2.07f, 1.23f, 3f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineTo(4f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(16f)
                close()
            }
        }.build()
        return _Fireplace!!
    }

@Suppress("ObjectPropertyName")
private var _Fireplace: ImageVector? = null
