package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentDataLock16: ImageVector
    get() {
        if (_DocumentDataLock16 != null) {
            return _DocumentDataLock16!!
        }
        _DocumentDataLock16 = ImageVector.Builder(
            name = "DocumentDataLock16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 5f)
                horizontalLineToRelative(3.25f)
                lineTo(10f, 1.25f)
                verticalLineTo(4.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveToRelative(0f, 1f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 4.5f)
                verticalLineTo(1f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 1f, 4f, 1.67f, 4f, 2.5f)
                verticalLineToRelative(2.9f)
                arcTo(3f, 3f, 0f, false, true, 8.5f, 8f)
                verticalLineToRelative(0.06f)
                arcTo(2f, 2f, 0f, false, true, 10f, 10f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -0.27f, 1f)
                horizontalLineToRelative(2.77f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(1.5f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(4f)
                close()
                moveTo(3.5f, 8f)
                verticalLineToRelative(1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-0.5f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
                moveToRelative(1f, 1f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(1f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _DocumentDataLock16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentDataLock16: ImageVector? = null
