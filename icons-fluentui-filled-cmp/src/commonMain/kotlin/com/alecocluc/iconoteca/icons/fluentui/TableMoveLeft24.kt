package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableMoveLeft24: ImageVector
    get() {
        if (_TableMoveLeft24 != null) {
            return _TableMoveLeft24!!
        }
        _TableMoveLeft24 = ImageVector.Builder(
            name = "TableMoveLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 21f)
                horizontalLineToRelative(1.75f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(0f, -6.5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(-5.52f, -5f)
                horizontalLineToRelative(4.02f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-4.02f)
                curveToRelative(0.04f, -0.25f, 0.02f, -0.5f, -0.05f, -0.75f)
                horizontalLineToRelative(0.82f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                horizontalLineToRelative(-0.82f)
                curveToRelative(0.07f, -0.24f, 0.09f, -0.5f, 0.05f, -0.75f)
                close()
                moveTo(16f, 8f)
                horizontalLineToRelative(5f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(16f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(-1.5f, -5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-5f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.75f)
                horizontalLineToRelative(4.25f)
                close()
                moveToRelative(0f, 13f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(16f)
                horizontalLineToRelative(5f)
                close()
                moveTo(4.5f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(3.75f)
                close()
                moveToRelative(4.75f, 5.44f)
                curveToRelative(0.3f, 0.27f, 0.34f, 0.75f, 0.06f, 1.06f)
                lineToRelative(-0.89f, 1f)
                horizontalLineToRelative(2.83f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(8.42f)
                lineToRelative(0.9f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, 1f)
                lineToRelative(-2f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1f)
                lineToRelative(2f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -0.06f)
                close()
            }
        }.build()
        return _TableMoveLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _TableMoveLeft24: ImageVector? = null
