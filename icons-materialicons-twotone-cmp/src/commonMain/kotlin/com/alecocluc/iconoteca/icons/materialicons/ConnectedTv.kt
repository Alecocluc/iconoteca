package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ConnectedTv: ImageVector
    get() {
        if (_ConnectedTv != null) {
            return _ConnectedTv!!
        }
        _ConnectedTv = ImageVector.Builder(
            name = "ConnectedTv",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 3f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                curveToRelative(1.1f, 0f, 1.99f, -0.9f, 1.99f, -2f)
                lineTo(22f, 5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 14f)
                horizontalLineTo(4f)
                verticalLineTo(5f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(12f)
                close()
                moveTo(5f, 14f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, -1.11f, -0.89f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, -3f)
                verticalLineToRelative(1.43f)
                curveToRelative(1.97f, 0f, 3.57f, 1.6f, 3.57f, 3.57f)
                horizontalLineTo(10f)
                curveToRelative(0f, -2.76f, -2.24f, -5f, -5f, -5f)
                close()
                moveToRelative(0f, -3f)
                verticalLineToRelative(1.45f)
                curveToRelative(3.61f, 0f, 6.55f, 2.93f, 6.55f, 6.55f)
                horizontalLineTo(13f)
                curveToRelative(0f, -4.42f, -3.59f, -8f, -8f, -8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 5f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(12f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _ConnectedTv!!
    }

@Suppress("ObjectPropertyName")
private var _ConnectedTv: ImageVector? = null
