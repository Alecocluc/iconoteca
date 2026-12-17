package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.TableMoveAbove32: ImageVector
    get() {
        if (_TableMoveAbove32 != null) {
            return _TableMoveAbove32!!
        }
        _TableMoveAbove32 = ImageVector.Builder(
            name = "TableMoveAbove32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-25f)
                close()
                moveToRelative(12.15f, 3.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(16.5f, 7.71f)
                verticalLineToRelative(6.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(7.7f)
                lineToRelative(-2.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(3f, -3f)
                close()
                moveTo(3.5f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(13f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(20f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-8f)
                close()
                moveToRelative(7.5f, 9f)
                horizontalLineTo(4f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(-7f, 1f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(7f)
                horizontalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 4f, 24.5f)
                verticalLineTo(21f)
                close()
                moveToRelative(17f, 7f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(3.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineTo(21f)
                close()
                moveToRelative(7f, -8f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(-16f, 8f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-8f)
                close()
            }
        }.build()
        return _TableMoveAbove32!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveAbove32: ImageVector? = null
