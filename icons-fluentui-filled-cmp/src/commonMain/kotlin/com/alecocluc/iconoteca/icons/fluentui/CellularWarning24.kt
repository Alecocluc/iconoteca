package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CellularWarning24: ImageVector
    get() {
        if (_CellularWarning24 != null) {
            return _CellularWarning24!!
        }
        _CellularWarning24 = ImageVector.Builder(
            name = "CellularWarning24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1.05f)
                curveToRelative(-0.7f, 0.14f, -1.36f, 0.59f, -1.74f, 1.33f)
                lineToRelative(-0.26f, 0.53f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(3f, -2f)
                verticalLineToRelative(4.5f)
                curveToRelative(0.3f, 0.21f, 0.55f, 0.51f, 0.74f, 0.88f)
                lineTo(21f, 14.91f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
                moveToRelative(-7.73f, 13.38f)
                lineTo(13f, 16.91f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 0.18f, 0.57f)
                lineToRelative(0.09f, -0.19f)
                close()
                moveTo(8f, 15f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(-4f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.98f)
                verticalLineToRelative(1.04f)
                arcTo(1f, 1f, 0f, false, true, 4f, 21f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.98f)
                verticalLineToRelative(-1.04f)
                arcTo(1f, 1f, 0f, false, true, 4f, 18f)
                close()
                moveToRelative(12.16f, -5.17f)
                lineToRelative(-4f, 8f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13.5f, 23f)
                horizontalLineToRelative(8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.34f, -2.17f)
                lineToRelative(-4f, -8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.68f, 0f)
                close()
                moveTo(18f, 15.5f)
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
        return _CellularWarning24!!
    }

@Suppress("ObjectPropertyName")
private var _CellularWarning24: ImageVector? = null
