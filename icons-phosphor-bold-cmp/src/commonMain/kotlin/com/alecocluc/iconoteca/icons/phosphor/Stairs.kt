package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Stairs: ImageVector
    get() {
        if (_Stairs != null) {
            return _Stairs!!
        }
        _Stairs = ImageVector.Builder(
            name = "Stairs",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 20f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 40f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 200f, 20f)
                close()
                moveTo(152f, 148f)
                horizontalLineToRelative(44f)
                verticalLineToRelative(16f)
                horizontalLineTo(116f)
                verticalLineTo(148f)
                close()
                moveToRelative(12f, -24f)
                verticalLineTo(108f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(16f)
                close()
                moveToRelative(32f, -80f)
                verticalLineTo(84f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(28f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(28f)
                horizontalLineTo(60f)
                verticalLineTo(44f)
                close()
                moveTo(60f, 212f)
                verticalLineTo(188f)
                horizontalLineTo(196f)
                verticalLineToRelative(24f)
                close()
            }
        }.build()
        return _Stairs!!
    }

@Suppress("ObjectPropertyName")
private var _Stairs: ImageVector? = null
