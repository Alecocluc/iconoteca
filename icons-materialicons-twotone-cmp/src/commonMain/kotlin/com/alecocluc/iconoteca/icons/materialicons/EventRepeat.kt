package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.EventRepeat: ImageVector
    get() {
        if (_EventRepeat != null) {
            return _EventRepeat!!
        }
        _EventRepeat = ImageVector.Builder(
            name = "EventRepeat",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5f, 6f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 12f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-1f)
                verticalLineTo(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineTo(8f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5f)
                verticalLineTo(10f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-2f, -4f)
                horizontalLineTo(5f)
                verticalLineTo(6f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-3.36f, 12f)
                arcToRelative(3.504f, 3.504f, 0f, false, false, 6.86f, -1f)
                curveToRelative(0f, -1.93f, -1.57f, -3.5f, -3.5f, -3.5f)
                curveToRelative(-0.95f, 0f, -1.82f, 0.38f, -2.45f, 1f)
                horizontalLineTo(18f)
                verticalLineTo(18f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(1.43f)
                curveToRelative(0.9f, -0.88f, 2.14f, -1.43f, 3.5f, -1.43f)
                curveToRelative(2.76f, 0f, 5f, 2.24f, 5f, 5f)
                arcToRelative(5.002f, 5.002f, 0f, false, true, -9.9f, 1f)
                horizontalLineToRelative(1.54f)
                close()
            }
        }.build()
        return _EventRepeat!!
    }

@Suppress("ObjectPropertyName")
private var _EventRepeat: ImageVector? = null
