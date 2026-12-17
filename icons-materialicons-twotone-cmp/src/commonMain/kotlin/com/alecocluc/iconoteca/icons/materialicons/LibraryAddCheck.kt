package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.LibraryAddCheck: ImageVector
    get() {
        if (_LibraryAddCheck != null) {
            return _LibraryAddCheck!!
        }
        _LibraryAddCheck = ImageVector.Builder(
            name = "LibraryAddCheck",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(8f, 16f)
                horizontalLineToRelative(12f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(2.4f, -6.91f)
                lineToRelative(2.07f, 2.08f)
                lineTo(17.6f, 6f)
                lineTo(19f, 7.41f)
                lineTo(12.47f, 14f)
                lineTo(9f, 10.5f)
                lineToRelative(1.4f, -1.41f)
                close()
            }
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
                moveToRelative(0f, 14f)
                horizontalLineTo(8f)
                verticalLineTo(4f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-7.53f, -2f)
                lineTo(9f, 10.5f)
                lineToRelative(1.4f, -1.41f)
                lineToRelative(2.07f, 2.08f)
                lineTo(17.6f, 6f)
                lineTo(19f, 7.41f)
                lineTo(12.47f, 14f)
                close()
                moveTo(4f, 20f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(14f)
                close()
            }
        }.build()
        return _LibraryAddCheck!!
    }

@Suppress("ObjectPropertyName")
private var _LibraryAddCheck: ImageVector? = null
