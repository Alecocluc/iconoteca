package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.FiberDvr: ImageVector
    get() {
        if (_FiberDvr != null) {
            return _FiberDvr!!
        }
        _FiberDvr = ImageVector.Builder(
            name = "FiberDvr",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 10.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(-13f, 0f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-3f)
                close()
                moveTo(21f, 3f)
                horizontalLineTo(3f)
                curveToRelative(-1.11f, 0f, -2f, 0.89f, -2f, 2f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(18f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.11f, -0.89f, -2f, -2f, -2f)
                close()
                moveTo(8f, 13.5f)
                curveToRelative(0f, 0.85f, -0.65f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(3f)
                verticalLineTo(9f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.85f, 0f, 1.5f, 0.65f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(4.62f, 1.5f)
                horizontalLineToRelative(-1.5f)
                lineTo(9.37f, 9f)
                horizontalLineToRelative(1.5f)
                lineToRelative(1f, 3.43f)
                lineToRelative(1f, -3.43f)
                horizontalLineToRelative(1.5f)
                lineToRelative(-1.75f, 6f)
                close()
                moveTo(21f, 11.5f)
                curveToRelative(0f, 0.6f, -0.4f, 1.15f, -0.9f, 1.4f)
                lineTo(21f, 15f)
                horizontalLineToRelative(-1.5f)
                lineToRelative(-0.85f, -2f)
                horizontalLineTo(17.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(16f)
                verticalLineTo(9f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.85f, 0f, 1.5f, 0.65f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _FiberDvr!!
    }

@Suppress("ObjectPropertyName")
private var _FiberDvr: ImageVector? = null
