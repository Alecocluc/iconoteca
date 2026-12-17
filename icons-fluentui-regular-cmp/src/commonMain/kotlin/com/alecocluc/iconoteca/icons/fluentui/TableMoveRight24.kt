package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableMoveRight24: ImageVector
    get() {
        if (_TableMoveRight24 != null) {
            return _TableMoveRight24!!
        }
        _TableMoveRight24 = ImageVector.Builder(
            name = "TableMoveRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-8.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-4.27f)
                arcTo(1.75f, 1.75f, 0f, false, true, 13.52f, 14f)
                horizontalLineTo(10f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(3.52f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 1.98f, -1.98f)
                verticalLineTo(3.75f)
                close()
                moveTo(4.5f, 14f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(14f, 8.5f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-5.5f, 0f)
                horizontalLineToRelative(-4f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(0f, 11f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(15.5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(1.5f, -4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(9.5f, -11.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(3.75f)
                close()
                moveToRelative(-4.75f, 5.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.06f, 1.06f)
                lineToRelative(0.89f, 1f)
                horizontalLineToRelative(-2.83f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.83f)
                lineToRelative(-0.89f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.12f, 1f)
                lineToRelative(2f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1f)
                lineToRelative(-2f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -0.06f)
                close()
            }
        }.build()
        return _TableMoveRight24!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveRight24: ImageVector? = null
