package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.LibraryMusic: ImageVector
    get() {
        if (_LibraryMusic != null) {
            return _LibraryMusic!!
        }
        _LibraryMusic = ImageVector.Builder(
            name = "LibraryMusic",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 2f)
                horizontalLineTo(8f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-2f, 5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                curveToRelative(0.57f, 0f, 1.08f, 0.19f, 1.5f, 0.51f)
                verticalLineTo(5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                close()
                moveTo(4f, 6f)
                horizontalLineTo(2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _LibraryMusic!!
    }

@Suppress("ObjectPropertyName")
private var _LibraryMusic: ImageVector? = null
