package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ConnectedTv: ImageVector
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
                moveTo(8.57f, 16f)
                horizontalLineTo(10f)
                curveToRelative(0f, -2.76f, -2.24f, -5f, -5f, -5f)
                verticalLineToRelative(1.43f)
                curveToRelative(1.97f, 0f, 3.57f, 1.6f, 3.57f, 3.57f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.55f, 16f)
                horizontalLineTo(13f)
                curveToRelative(0f, -4.42f, -3.59f, -8f, -8f, -8f)
                verticalLineToRelative(1.45f)
                curveToRelative(3.61f, 0f, 6.55f, 2.93f, 6.55f, 6.55f)
                close()
                moveTo(5f, 14f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, -1.11f, -0.89f, -2f, -2f, -2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 3f)
                horizontalLineTo(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(6f)
                verticalLineTo(3f)
                close()
                moveToRelative(-2f, 14f)
                horizontalLineTo(4f)
                verticalLineTo(5f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(12f)
                close()
            }
        }.build()
        return _ConnectedTv!!
    }

@Suppress("ObjectPropertyName")
private var _ConnectedTv: ImageVector? = null
