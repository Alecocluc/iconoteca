package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.RestorePage: ImageVector
    get() {
        if (_RestorePage != null) {
            return _RestorePage!!
        }
        _RestorePage = ImageVector.Builder(
            name = "RestorePage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6f, 4f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(12f)
                verticalLineTo(8.83f)
                lineTo(13.17f, 4f)
                horizontalLineTo(6f)
                close()
                moveToRelative(10.72f, 9f)
                curveToRelative(0f, 2.48f, -2.02f, 4.5f, -4.5f, 4.5f)
                arcToRelative(4.51f, 4.51f, 0f, false, true, -4.12f, -2.7f)
                horizontalLineToRelative(1.54f)
                curveToRelative(0.57f, 0.81f, 1.51f, 1.35f, 2.58f, 1.35f)
                arcToRelative(3.15f, 3.15f, 0f, true, false, 0f, -6.3f)
                curveToRelative(-1.21f, 0f, -2.27f, 0.7f, -2.79f, 1.71f)
                lineTo(10.88f, 13f)
                horizontalLineToRelative(-3.6f)
                verticalLineTo(9.4f)
                lineToRelative(1.17f, 1.17f)
                curveToRelative(0.8f, -1.24f, 2.19f, -2.07f, 3.78f, -2.07f)
                curveToRelative(2.48f, 0f, 4.49f, 2.02f, 4.49f, 4.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                horizontalLineTo(6f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                lineTo(4f, 20f)
                curveToRelative(0f, 1.1f, 0.89f, 2f, 1.99f, 2f)
                horizontalLineTo(18f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(8f)
                lineToRelative(-6f, -6f)
                close()
                moveToRelative(4f, 18f)
                horizontalLineTo(6f)
                verticalLineTo(4f)
                horizontalLineToRelative(7.17f)
                lineTo(18f, 8.83f)
                verticalLineTo(20f)
                close()
                moveToRelative(-9.55f, -9.43f)
                lineTo(7.28f, 9.4f)
                verticalLineTo(13f)
                horizontalLineToRelative(3.6f)
                lineToRelative(-1.44f, -1.44f)
                arcToRelative(3.15f, 3.15f, 0f, false, true, 2.79f, -1.71f)
                arcToRelative(3.15f, 3.15f, 0f, true, true, 0f, 6.3f)
                arcToRelative(3.14f, 3.14f, 0f, false, true, -2.58f, -1.35f)
                horizontalLineTo(8.1f)
                arcToRelative(4.51f, 4.51f, 0f, false, false, 4.12f, 2.7f)
                curveToRelative(2.48f, 0f, 4.5f, -2.02f, 4.5f, -4.5f)
                reflectiveCurveToRelative(-2.02f, -4.5f, -4.5f, -4.5f)
                curveToRelative(-1.59f, 0f, -2.97f, 0.83f, -3.77f, 2.07f)
                close()
            }
        }.build()
        return _RestorePage!!
    }

@Suppress("ObjectPropertyName")
private var _RestorePage: ImageVector? = null
