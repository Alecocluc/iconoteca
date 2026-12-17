package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableDismiss28: ImageVector
    get() {
        if (_TableDismiss28 != null) {
            return _TableDismiss28!!
        }
        _TableDismiss28 = ImageVector.Builder(
            name = "TableDismiss28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(6.5f)
                horizontalLineTo(3f)
                verticalLineTo(6.75f)
                close()
                moveTo(3f, 11f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6.5f)
                verticalLineToRelative(-6f)
                horizontalLineTo(3f)
                close()
                moveToRelative(0f, 7.5f)
                verticalLineToRelative(2.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(-6.5f)
                horizontalLineTo(3f)
                close()
                moveToRelative(8f, 6.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(7.47f, 7.47f, 0f, false, true, -1.23f, -6.5f)
                horizontalLineTo(11f)
                verticalLineTo(25f)
                close()
                moveToRelative(14f, -14f)
                verticalLineToRelative(3.5f)
                arcToRelative(7.47f, 7.47f, 0f, false, false, -6.5f, -1.23f)
                verticalLineTo(11f)
                horizontalLineTo(25f)
                close()
                moveToRelative(-8f, 0f)
                verticalLineToRelative(2.87f)
                arcTo(7.53f, 7.53f, 0f, false, false, 13.87f, 17f)
                horizontalLineTo(11f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(8f, -1.5f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(18.5f)
                verticalLineToRelative(6.5f)
                horizontalLineTo(25f)
                close()
                moveTo(17f, 3f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6.5f)
                horizontalLineToRelative(6f)
                verticalLineTo(3f)
                close()
                moveToRelative(10f, 17.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-9.15f, -3.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.64f, 2.65f)
                lineToRelative(-2.64f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.65f, -2.64f)
                lineToRelative(2.65f, 2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2.64f, -2.65f)
                lineToRelative(2.64f, -2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2.65f, 2.64f)
                lineToRelative(-2.65f, -2.64f)
                close()
            }
        }.build()
        return _TableDismiss28!!
    }

@Suppress("ObjectPropertyName")
private var _TableDismiss28: ImageVector? = null
