package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Outbox: ImageVector
    get() {
        if (_Outbox != null) {
            return _Outbox!!
        }
        _Outbox = ImageVector.Builder(
            name = "Outbox",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.21f, 11f)
                horizontalLineTo(11f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1.79f)
                curveToRelative(0.45f, 0f, 0.67f, -0.54f, 0.35f, -0.85f)
                lineToRelative(-2.79f, -2.79f)
                curveToRelative(-0.2f, -0.2f, -0.51f, -0.2f, -0.71f, 0f)
                lineToRelative(-2.79f, 2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.36f, 0.85f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 11f)
                horizontalLineToRelative(-3.02f)
                curveToRelative(-0.63f, 0f, -1.22f, 0.3f, -1.6f, 0.8f)
                curveToRelative(-0.54f, 0.73f, -1.4f, 1.2f, -2.38f, 1.2f)
                reflectiveCurveToRelative(-1.84f, -0.47f, -2.38f, -1.2f)
                curveToRelative(-0.38f, -0.5f, -0.97f, -0.8f, -1.6f, -0.8f)
                horizontalLineTo(5f)
                verticalLineTo(5f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(9f)
                close()
            }
        }.build()
        return _Outbox!!
    }

@Suppress("ObjectPropertyName")
private var _Outbox: ImageVector? = null
