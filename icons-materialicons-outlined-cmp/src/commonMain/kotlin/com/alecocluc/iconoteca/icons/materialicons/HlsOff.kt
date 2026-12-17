package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.HlsOff: ImageVector
    get() {
        if (_HlsOff != null) {
            return _HlsOff!!
        }
        _HlsOff = ImageVector.Builder(
            name = "HlsOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.83f, 15f)
                horizontalLineToRelative(1.67f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(17f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineTo(19f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                verticalLineTo(13f)
                horizontalLineToRelative(-1.17f)
                lineToRelative(2f, 2f)
                close()
                moveTo(8f, 10.83f)
                verticalLineTo(15f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(15f)
                horizontalLineTo(3f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(9.33f)
                lineTo(1.39f, 4.22f)
                lineTo(2.8f, 2.81f)
                lineToRelative(18.38f, 18.38f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(-7.6f, -7.6f)
                horizontalLineTo(10f)
                verticalLineToRelative(-2.17f)
                lineToRelative(-2f, -2f)
                close()
            }
        }.build()
        return _HlsOff!!
    }

@Suppress("ObjectPropertyName")
private var _HlsOff: ImageVector? = null
