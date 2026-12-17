package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableMoveBelow24: ImageVector
    get() {
        if (_TableMoveBelow24 != null) {
            return _TableMoveBelow24!!
        }
        _TableMoveBelow24 = ImageVector.Builder(
            name = "TableMoveBelow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 9.5f)
                verticalLineToRelative(4.02f)
                curveToRelative(0.25f, -0.04f, 0.5f, -0.02f, 0.75f, 0.05f)
                verticalLineToRelative(-0.82f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                verticalLineToRelative(0.82f)
                curveToRelative(0.24f, -0.07f, 0.5f, -0.09f, 0.75f, -0.05f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(8f, 9.5f)
                verticalLineToRelative(5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(5f)
                close()
                moveTo(9.5f, 8f)
                horizontalLineToRelative(5f)
                verticalLineTo(3f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                close()
                moveTo(16f, 9.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(4.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(21f, 8f)
                horizontalLineToRelative(-5f)
                verticalLineTo(3f)
                horizontalLineToRelative(1.75f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineTo(8f)
                close()
                moveTo(8f, 8f)
                horizontalLineTo(3f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineTo(8f)
                verticalLineToRelative(5f)
                close()
                moveTo(3.75f, 19.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(3.75f)
                close()
                moveToRelative(5.44f, -4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -0.06f)
                lineToRelative(1f, 0.89f)
                verticalLineToRelative(-2.83f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(2.83f)
                lineToRelative(1f, -0.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1f, 1.13f)
                lineToRelative(-2.25f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1f, 0f)
                lineToRelative(-2.25f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.06f, -1.06f)
                close()
            }
        }.build()
        return _TableMoveBelow24!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveBelow24: ImageVector? = null
