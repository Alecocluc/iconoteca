package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.HdrOffSelect: ImageVector
    get() {
        if (_HdrOffSelect != null) {
            return _HdrOffSelect!!
        }
        _HdrOffSelect = ImageVector.Builder(
            name = "HdrOffSelect",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 18.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.8f, -0.7f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(13f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1.1f)
                lineToRelative(0.9f, 2f)
                horizontalLineTo(18f)
                lineToRelative(-0.9f, -2.1f)
                curveToRelative(0.5f, -0.3f, 0.9f, -0.8f, 0.9f, -1.4f)
                close()
                moveToRelative(-1.5f, 0f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(-13f, -0.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineTo(0f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(2f)
                verticalLineTo(22f)
                horizontalLineTo(5f)
                verticalLineToRelative(-6f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(6.5f, -2f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(6f)
                horizontalLineTo(10f)
                curveToRelative(0.8f, 0f, 1.5f, -0.7f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.8f, -0.7f, -1.5f, -1.5f, -1.5f)
                close()
                moveToRelative(0f, 4.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(14f, -0.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineTo(22f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(20f)
                close()
                moveTo(10.98f, 4.15f)
                lineTo(9.42f, 2.59f)
                curveToRelative(5.1f, -2.42f, 10.41f, 2.89f, 7.99f, 7.99f)
                lineToRelative(-1.56f, -1.56f)
                curveToRelative(0.81f, -2.96f, -1.91f, -5.68f, -4.87f, -4.87f)
                close()
                moveTo(6.34f, 2.34f)
                lineTo(4.93f, 3.76f)
                lineToRelative(1.66f, 1.66f)
                curveToRelative(-2.42f, 5.1f, 2.89f, 10.41f, 7.99f, 7.99f)
                lineToRelative(1.66f, 1.66f)
                lineToRelative(1.41f, -1.41f)
                lineTo(6.34f, 2.34f)
                close()
                moveToRelative(1.81f, 4.64f)
                lineToRelative(4.87f, 4.87f)
                curveToRelative(-2.96f, 0.81f, -5.68f, -1.91f, -4.87f, -4.87f)
                close()
            }
        }.build()
        return _HdrOffSelect!!
    }

@Suppress("ObjectPropertyName")
private var _HdrOffSelect: ImageVector? = null
