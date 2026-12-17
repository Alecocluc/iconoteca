package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableMoveRight28: ImageVector
    get() {
        if (_TableMoveRight28 != null) {
            return _TableMoveRight28!!
        }
        _TableMoveRight28 = ImageVector.Builder(
            name = "TableMoveRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.5f, 24.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(20.5f)
                close()
                moveTo(11f, 3f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-6f)
                verticalLineTo(3f)
                close()
                moveTo(6.75f, 3f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(6.5f)
                horizontalLineTo(3f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                close()
                moveTo(3f, 17f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6.5f)
                verticalLineToRelative(6f)
                horizontalLineTo(3f)
                close()
                moveToRelative(0f, 4.25f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(6.5f)
                verticalLineTo(25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                close()
                moveToRelative(14f, 3.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(-6.5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                close()
                moveTo(11f, 11f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-1.25f)
                horizontalLineToRelative(-1f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, -3.5f)
                horizontalLineToRelative(1f)
                verticalLineTo(11f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(7.69f, 4.75f)
                lineToRelative(0.89f, -1f)
                horizontalLineTo(16f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.58f)
                lineToRelative(-0.9f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.13f, -1f)
                lineToRelative(2f, 2.25f)
                curveToRelative(0.25f, 0.29f, 0.25f, 0.71f, 0f, 1f)
                lineToRelative(-2f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.12f, -1f)
                close()
            }
        }.build()
        return _TableMoveRight28!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveRight28: ImageVector? = null
