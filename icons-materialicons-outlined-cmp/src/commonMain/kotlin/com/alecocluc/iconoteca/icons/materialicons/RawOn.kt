package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.RawOn: ImageVector
    get() {
        if (_RawOn != null) {
            return _RawOn!!
        }
        _RawOn = ImageVector.Builder(
            name = "RawOn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 9f)
                horizontalLineTo(3f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1.1f)
                lineToRelative(0.9f, 2f)
                horizontalLineTo(8f)
                lineToRelative(-0.9f, -2.1f)
                curveToRelative(0.5f, -0.3f, 0.9f, -0.8f, 0.9f, -1.4f)
                verticalLineToRelative(-1f)
                curveTo(8f, 9.7f, 7.3f, 9f, 6.5f, 9f)
                close()
                moveToRelative(0f, 2.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                close()
                moveTo(10.25f, 9f)
                lineToRelative(-1.5f, 6f)
                horizontalLineToRelative(1.5f)
                lineToRelative(0.38f, -1.5f)
                horizontalLineToRelative(1.75f)
                lineToRelative(0.37f, 1.5f)
                horizontalLineToRelative(1.5f)
                lineToRelative(-1.5f, -6f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(0.75f, 3f)
                lineToRelative(0.25f, -1f)
                horizontalLineToRelative(0.5f)
                lineToRelative(0.25f, 1f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(8.98f, -3f)
                lineToRelative(-0.74f, 3f)
                lineToRelative(-0.74f, -3f)
                horizontalLineToRelative(-1.52f)
                lineToRelative(-0.74f, 3f)
                lineToRelative(-0.74f, -3f)
                horizontalLineTo(14f)
                lineToRelative(1.5f, 6f)
                horizontalLineToRelative(1.48f)
                lineToRelative(0.76f, -3.04f)
                lineToRelative(0.76f, 3.04f)
                horizontalLineToRelative(1.48f)
                lineToRelative(1.5f, -6f)
                close()
            }
        }.build()
        return _RawOn!!
    }

@Suppress("ObjectPropertyName")
private var _RawOn: ImageVector? = null
