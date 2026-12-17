package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CellularWarning20: ImageVector
    get() {
        if (_CellularWarning20 != null) {
            return _CellularWarning20!!
        }
        _CellularWarning20 = ImageVector.Builder(
            name = "CellularWarning20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.41f)
                verticalLineToRelative(7.12f)
                lineToRelative(-0.7f, -1.42f)
                curveToRelative(-0.09f, -0.17f, -0.19f, -0.31f, -0.3f, -0.44f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.28f, 0.23f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(10f, 15.53f)
                lineToRelative(1f, -2f)
                verticalLineTo(8.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0.1f)
                verticalLineToRelative(7.03f)
                close()
                moveToRelative(3f, -5.85f)
                curveToRelative(0.27f, -0.32f, 0.62f, -0.52f, 1f, -0.62f)
                verticalLineTo(6.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0.1f)
                verticalLineToRelative(3.17f)
                close()
                moveTo(7.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.4f)
                verticalLineToRelative(5.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.99f, 0.09f)
                verticalLineToRelative(-5.1f)
                curveToRelative(0f, -0.27f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-3f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.4f)
                verticalLineToRelative(3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.09f)
                verticalLineToRelative(-3.1f)
                curveToRelative(0f, -0.27f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(9.1f, -1.45f)
                lineToRelative(-3.5f, 7f)
                arcTo(1f, 1f, 0f, false, false, 11f, 19f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, -1.45f)
                lineToRelative(-3.5f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.8f, 0f)
                close()
                moveTo(15f, 12.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(-0.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _CellularWarning20!!
    }

@Suppress("ObjectPropertyName")
private var _CellularWarning20: ImageVector? = null
