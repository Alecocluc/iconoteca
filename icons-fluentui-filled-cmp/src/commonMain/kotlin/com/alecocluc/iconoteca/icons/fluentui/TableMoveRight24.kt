package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableMoveRight24: ImageVector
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
                moveTo(8f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(5f)
                verticalLineTo(3f)
                close()
                moveToRelative(0f, 6.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(1.5f, 5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(4.02f)
                curveToRelative(-0.04f, 0.25f, -0.02f, 0.5f, 0.05f, 0.75f)
                horizontalLineToRelative(-0.82f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, 3.5f)
                horizontalLineToRelative(0.82f)
                curveToRelative(-0.07f, 0.24f, -0.09f, 0.5f, -0.05f, 0.75f)
                horizontalLineTo(9.5f)
                close()
                moveTo(8f, 16f)
                horizontalLineTo(3f)
                verticalLineToRelative(1.75f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineTo(8f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(1.5f, 5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, 0.75f)
                horizontalLineTo(9.5f)
                close()
                moveToRelative(0f, -13f)
                verticalLineTo(3f)
                horizontalLineToRelative(4.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(10f, 12.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(16.5f)
                close()
                moveToRelative(-4.75f, -5.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.06f, -1.06f)
                lineToRelative(0.89f, -1f)
                horizontalLineToRelative(-2.83f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.83f)
                lineToRelative(-0.89f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.12f, -1f)
                lineToRelative(2f, 2.25f)
                curveToRelative(0.25f, 0.29f, 0.25f, 0.71f, 0f, 1f)
                lineToRelative(-2f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 0.06f)
                close()
            }
        }.build()
        return _TableMoveRight24!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveRight24: ImageVector? = null
