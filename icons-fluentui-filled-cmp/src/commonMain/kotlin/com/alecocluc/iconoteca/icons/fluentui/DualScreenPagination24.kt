package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DualScreenPagination24: ImageVector
    get() {
        if (_DualScreenPagination24 != null) {
            return _DualScreenPagination24!!
        }
        _DualScreenPagination24 = ImageVector.Builder(
            name = "DualScreenPagination24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.25f, 4f)
                curveTo(21.2f, 4f, 22f, 4.8f, 22f, 5.75f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.97f, -0.79f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(13f)
                curveToRelative(-0.09f, 0f, -0.17f, 0f, -0.26f, -0.02f)
                verticalLineTo(4.02f)
                lineTo(13f, 4f)
                horizontalLineToRelative(7.25f)
                close()
                moveTo(11f, 4f)
                curveToRelative(0.08f, 0f, 0.16f, 0f, 0.24f, 0.02f)
                verticalLineToRelative(15.96f)
                lineTo(11f, 20f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 20f, 2f, 19.2f, 2f, 18.25f)
                verticalLineTo(5.75f)
                curveTo(2f, 4.8f, 2.78f, 4f, 3.75f, 4f)
                horizontalLineTo(11f)
                close()
                moveToRelative(6.63f, 12.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(2.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(-5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
            }
        }.build()
        return _DualScreenPagination24!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenPagination24: ImageVector? = null
