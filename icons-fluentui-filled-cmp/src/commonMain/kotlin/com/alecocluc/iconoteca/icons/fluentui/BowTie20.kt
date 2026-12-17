package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BowTie20: ImageVector
    get() {
        if (_BowTie20 != null) {
            return _BowTie20!!
        }
        _BowTie20 = ImageVector.Builder(
            name = "BowTie20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.46f, 4.63f)
                arcToRelative(2f, 2f, 0f, false, true, 0.7f, 0.63f)
                curveTo(8.38f, 5.1f, 8.68f, 5f, 9f, 5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.31f, 0f, 0.6f, 0.1f, 0.85f, 0.26f)
                arcToRelative(2f, 2f, 0f, false, true, 0.7f, -0.63f)
                lineToRelative(2.5f, -1.36f)
                arcTo(2f, 2f, 0f, false, true, 18f, 5.03f)
                verticalLineToRelative(4.94f)
                arcToRelative(2f, 2f, 0f, false, true, -2.96f, 1.76f)
                lineToRelative(-2.5f, -1.36f)
                arcToRelative(2f, 2f, 0f, false, true, -0.7f, -0.63f)
                arcTo(1.5f, 1.5f, 0f, false, true, 11f, 10f)
                horizontalLineTo(9f)
                curveToRelative(-0.31f, 0f, -0.6f, -0.1f, -0.85f, -0.26f)
                arcToRelative(2f, 2f, 0f, false, true, -0.7f, 0.63f)
                lineToRelative(-2.5f, 1.36f)
                arcTo(2f, 2f, 0f, false, true, 2f, 9.97f)
                verticalLineTo(5.03f)
                arcToRelative(2f, 2f, 0f, false, true, 2.96f, -1.76f)
                lineToRelative(2.5f, 1.36f)
                close()
                moveTo(5.5f, 7.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
                moveTo(14f, 7f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(-5.7f, 4.05f)
                lineToRelative(-0.36f, 0.2f)
                lineToRelative(-2.4f, 1.3f)
                lineToRelative(-0.96f, 2.4f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5.98f, 17f)
                horizontalLineTo(7.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(-0.6f)
                lineToRelative(-0.1f, 0.05f)
                close()
                moveTo(11f, 15.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(0.6f)
                lineToRelative(0.18f, 0.1f)
                lineToRelative(0.28f, 0.14f)
                lineToRelative(2.4f, 1.3f)
                lineToRelative(0.96f, 2.4f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.4f, 2.06f)
                horizontalLineTo(12.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                close()
            }
        }.build()
        return _BowTie20!!
    }

@Suppress("ObjectPropertyName")
private var _BowTie20: ImageVector? = null
