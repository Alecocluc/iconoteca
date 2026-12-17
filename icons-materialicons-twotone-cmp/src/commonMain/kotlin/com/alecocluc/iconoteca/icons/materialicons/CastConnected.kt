package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.CastConnected: ImageVector
    get() {
        if (_CastConnected != null) {
            return _CastConnected!!
        }
        _CastConnected = ImageVector.Builder(
            name = "CastConnected",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(17f, 9f)
                horizontalLineTo(5.95f)
                curveToRelative(2.83f, 1.17f, 5.15f, 3.3f, 6.56f, 6f)
                horizontalLineTo(17f)
                verticalLineTo(9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 18f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                curveToRelative(0f, -1.66f, -1.34f, -3f, -3f, -3f)
                close()
                moveToRelative(0f, -4f)
                verticalLineToRelative(2f)
                curveToRelative(2.76f, 0f, 5f, 2.24f, 5f, 5f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, -3.87f, -3.13f, -7f, -7f, -7f)
                close()
                moveToRelative(0f, -4f)
                verticalLineToRelative(2f)
                arcToRelative(9f, 9f, 0f, false, true, 9f, 9f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, -6.08f, -4.93f, -11f, -11f, -11f)
                close()
                moveToRelative(20f, -7f)
                horizontalLineTo(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineTo(5f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(7f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(5f, 7f)
                verticalLineToRelative(1.63f)
                curveToRelative(0.32f, 0.1f, 0.63f, 0.24f, 0.95f, 0.37f)
                horizontalLineTo(17f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-4.49f)
                curveToRelative(0.15f, 0.29f, 0.29f, 0.58f, 0.42f, 0.88f)
                curveToRelative(0.16f, 0.36f, 0.31f, 0.74f, 0.44f, 1.12f)
                horizontalLineTo(19f)
                verticalLineTo(7f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _CastConnected!!
    }

@Suppress("ObjectPropertyName")
private var _CastConnected: ImageVector? = null
