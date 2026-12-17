package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Subscriptions: ImageVector
    get() {
        if (_Subscriptions != null) {
            return _Subscriptions!!
        }
        _Subscriptions = ImageVector.Builder(
            name = "Subscriptions",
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
                horizontalLineToRelative(16f)
                verticalLineToRelative(-8f)
                horizontalLineTo(4f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(6f, -7.27f)
                lineTo(16f, 16f)
                lineToRelative(-6f, 3.26f)
                verticalLineToRelative(-6.53f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 6f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(2f, -4f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(14f, 8f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 10f)
                horizontalLineTo(4f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(-10f, -7.27f)
                verticalLineToRelative(6.53f)
                lineTo(16f, 16f)
                close()
            }
        }.build()
        return _Subscriptions!!
    }

@Suppress("ObjectPropertyName")
private var _Subscriptions: ImageVector? = null
