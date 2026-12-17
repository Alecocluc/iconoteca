package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AutoFitWidth24: ImageVector
    get() {
        if (_AutoFitWidth24 != null) {
            return _AutoFitWidth24!!
        }
        _AutoFitWidth24 = ImageVector.Builder(
            name = "AutoFitWidth24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 18f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(16f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-5.21f, -4.2f)
                lineToRelative(-0.09f, 0.1f)
                arcToRelative(1f, 1f, 0f, false, false, 1.5f, 1.3f)
                lineToRelative(2.36f, -2.34f)
                curveToRelative(0.27f, -0.18f, 0.44f, -0.5f, 0.44f, -0.86f)
                reflectiveCurveToRelative(-0.17f, -0.68f, -0.44f, -0.86f)
                lineTo(15.2f, 8.78f)
                lineToRelative(-0.1f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, false, -1.3f, 0.1f)
                horizontalLineToRelative(-0.01f)
                lineToRelative(-0.09f, 0.1f)
                arcToRelative(1f, 1f, 0f, false, false, 0.1f, 1.3f)
                lineToRelative(0.79f, 0.8f)
                horizontalLineTo(9.4f)
                lineToRelative(0.8f, -0.8f)
                lineToRelative(0.1f, -0.11f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.19f)
                horizontalLineToRelative(-0.01f)
                lineToRelative(-0.1f, -0.1f)
                lineToRelative(-0.1f, -0.1f)
                lineToRelative(-0.02f, -0.01f)
                arcToRelative(1f, 1f, 0f, false, false, -1.17f, 0f)
                lineToRelative(-0.01f, 0.01f)
                lineToRelative(-0.1f, 0.09f)
                lineToRelative(-2.36f, 2.35f)
                lineToRelative(-0.07f, 0.05f)
                curveToRelative(-0.23f, 0.2f, -0.37f, 0.49f, -0.37f, 0.81f)
                curveToRelative(0f, 0.36f, 0.17f, 0.68f, 0.44f, 0.86f)
                lineToRelative(2.36f, 2.36f)
                lineToRelative(0.1f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.4f)
                lineToRelative(-0.09f, -0.1f)
                lineToRelative(-0.8f, -0.8f)
                horizontalLineToRelative(5.18f)
                lineToRelative(-0.8f, 0.8f)
                close()
            }
        }.build()
        return _AutoFitWidth24!!
    }

@Suppress("ObjectPropertyName")
private var _AutoFitWidth24: ImageVector? = null
