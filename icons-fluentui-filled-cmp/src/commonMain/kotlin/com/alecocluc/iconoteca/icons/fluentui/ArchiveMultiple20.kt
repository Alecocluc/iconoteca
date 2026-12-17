package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArchiveMultiple20: ImageVector
    get() {
        if (_ArchiveMultiple20 != null) {
            return _ArchiveMultiple20!!
        }
        _ArchiveMultiple20 = ImageVector.Builder(
            name = "ArchiveMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2f)
                curveTo(2.67f, 2f, 2f, 2.67f, 2f, 3.5f)
                verticalLineToRelative(1f)
                curveTo(2f, 5.33f, 2.67f, 6f, 3.5f, 6f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-11f)
                close()
                moveTo(15f, 7f)
                horizontalLineTo(3f)
                verticalLineToRelative(5.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 16f)
                horizontalLineToRelative(5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(7f)
                close()
                moveTo(7f, 8.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(8.5f, 18f)
                curveToRelative(-0.95f, 0f, -1.82f, -0.38f, -2.45f, -1f)
                horizontalLineToRelative(6.45f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(7.09f)
                curveToRelative(0.58f, 0.2f, 1f, 0.76f, 1f, 1.41f)
                verticalLineToRelative(5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _ArchiveMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveMultiple20: ImageVector? = null
