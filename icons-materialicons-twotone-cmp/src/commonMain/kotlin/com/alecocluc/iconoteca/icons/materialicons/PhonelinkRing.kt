package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PhonelinkRing: ImageVector
    get() {
        if (_PhonelinkRing != null) {
            return _PhonelinkRing!!
        }
        _PhonelinkRing = ImageVector.Builder(
            name = "PhonelinkRing",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 4f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(16f)
                horizontalLineTo(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 1f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 19f)
                horizontalLineTo(4f)
                verticalLineTo(4f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(16f)
                close()
                moveToRelative(6.1f, -12.3f)
                lineToRelative(-1f, 1f)
                curveToRelative(1.8f, 1.8f, 1.8f, 4.6f, 0f, 6.5f)
                lineToRelative(1f, 1f)
                curveToRelative(2.5f, -2.3f, 2.5f, -6.1f, 0f, -8.5f)
                close()
                moveTo(17f, 10.8f)
                curveToRelative(0.5f, 0.7f, 0.5f, 1.6f, 0f, 2.3f)
                lineToRelative(1f, 1f)
                curveToRelative(1.2f, -1.2f, 1.2f, -3f, 0f, -4.3f)
                lineToRelative(-1f, 1f)
                close()
            }
        }.build()
        return _PhonelinkRing!!
    }

@Suppress("ObjectPropertyName")
private var _PhonelinkRing: ImageVector? = null
