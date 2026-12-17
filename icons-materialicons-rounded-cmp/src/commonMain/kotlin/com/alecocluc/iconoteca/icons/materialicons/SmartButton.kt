package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SmartButton: ImageVector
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
                moveToRelative(-7.96f, 8.99f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.91f, 0f)
                lineToRelative(0.63f, -1.4f)
                lineToRelative(1.4f, -0.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.91f)
                lineToRelative(-1.4f, -0.63f)
                lineToRelative(-0.63f, -1.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.91f, 0f)
                lineToRelative(-0.63f, 1.4f)
                lineToRelative(-1.4f, 0.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.91f)
                lineToRelative(1.4f, 0.63f)
                lineToRelative(0.63f, 1.4f)
                close()
                moveToRelative(2.7f, -4.56f)
                curveToRelative(0.1f, 0.22f, 0.42f, 0.22f, 0.52f, 0f)
                lineToRelative(0.36f, -0.8f)
                lineToRelative(0.8f, -0.36f)
                curveToRelative(0.22f, -0.1f, 0.22f, -0.42f, 0f, -0.52f)
                lineToRelative(-0.8f, -0.36f)
                lineToRelative(-0.36f, -0.8f)
                arcToRelative(0.287f, 0.287f, 0f, false, false, -0.52f, 0f)
                lineToRelative(-0.36f, 0.8f)
                lineToRelative(-0.8f, 0.36f)
                curveToRelative(-0.22f, 0.1f, -0.22f, 0.42f, 0f, 0.52f)
                lineToRelative(0.8f, 0.36f)
                lineToRelative(0.36f, 0.8f)
                close()
            }
        }.build()
        return _SmartButton!!
    }

@Suppress("ObjectPropertyName")
private var _SmartButton: ImageVector? = null
