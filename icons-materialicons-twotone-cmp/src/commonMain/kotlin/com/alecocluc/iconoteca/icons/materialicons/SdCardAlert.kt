package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SdCardAlert: ImageVector
    get() {
        if (_SdCardAlert != null) {
            return _SdCardAlert!!
        }
        _SdCardAlert = ImageVector.Builder(
            name = "SdCardAlert",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6f, 8.83f)
                verticalLineTo(20f)
                horizontalLineToRelative(12f)
                verticalLineTo(4f)
                horizontalLineToRelative(-7.17f)
                lineTo(6f, 8.83f)
                close()
                moveTo(11f, 8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(8f)
                close()
                moveToRelative(0f, 7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 2f)
                horizontalLineToRelative(-8f)
                lineTo(4f, 8f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 18f)
                horizontalLineTo(6f)
                verticalLineTo(8.83f)
                lineTo(10.83f, 4f)
                horizontalLineTo(18f)
                verticalLineToRelative(16f)
                close()
                moveToRelative(-7f, -5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, -7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _SdCardAlert!!
    }

@Suppress("ObjectPropertyName")
private var _SdCardAlert: ImageVector? = null
