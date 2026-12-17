package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArchiveMultiple20: ImageVector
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
                moveTo(7.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(-4f, -6f)
                curveTo(2.67f, 2f, 2f, 2.67f, 2f, 3.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.66f, 0.42f, 1.21f, 1f, 1.42f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 7f)
                verticalLineToRelative(5.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6.5f, 16f)
                horizontalLineToRelative(5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.08f)
                curveToRelative(0.58f, -0.2f, 1f, -0.76f, 1f, -1.42f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-11f)
                close()
                moveTo(4f, 12.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 12.5f)
                close()
                moveToRelative(-1f, -9f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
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
