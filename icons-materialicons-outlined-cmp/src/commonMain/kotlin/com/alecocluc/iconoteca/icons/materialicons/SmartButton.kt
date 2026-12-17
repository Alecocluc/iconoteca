package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SmartButton: ImageVector
    get() {
        if (_SmartButton != null) {
            return _SmartButton!!
        }
        _SmartButton = ImageVector.Builder(
            name = "SmartButton",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 9f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1f)
                verticalLineTo(9f)
                horizontalLineTo(4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(9f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                close()
                moveToRelative(-7.5f, 10f)
                lineToRelative(1.09f, -2.41f)
                lineTo(18f, 15.5f)
                lineToRelative(-2.41f, -1.09f)
                lineTo(14.5f, 12f)
                lineToRelative(-1.09f, 2.41f)
                lineTo(11f, 15.5f)
                lineToRelative(2.41f, 1.09f)
                lineTo(14.5f, 19f)
                close()
                moveToRelative(2.5f, -5f)
                lineToRelative(0.62f, -1.38f)
                lineTo(19f, 12f)
                lineToRelative(-1.38f, -0.62f)
                lineTo(17f, 10f)
                lineToRelative(-0.62f, 1.38f)
                lineTo(15f, 12f)
                lineToRelative(1.38f, 0.62f)
                lineTo(17f, 14f)
                close()
                moveToRelative(-2.5f, 5f)
                lineToRelative(1.09f, -2.41f)
                lineTo(18f, 15.5f)
                lineToRelative(-2.41f, -1.09f)
                lineTo(14.5f, 12f)
                lineToRelative(-1.09f, 2.41f)
                lineTo(11f, 15.5f)
                lineToRelative(2.41f, 1.09f)
                lineTo(14.5f, 19f)
                close()
                moveToRelative(2.5f, -5f)
                lineToRelative(0.62f, -1.38f)
                lineTo(19f, 12f)
                lineToRelative(-1.38f, -0.62f)
                lineTo(17f, 10f)
                lineToRelative(-0.62f, 1.38f)
                lineTo(15f, 12f)
                lineToRelative(1.38f, 0.62f)
                lineTo(17f, 14f)
                close()
            }
        }.build()
        return _SmartButton!!
    }

@Suppress("ObjectPropertyName")
private var _SmartButton: ImageVector? = null
