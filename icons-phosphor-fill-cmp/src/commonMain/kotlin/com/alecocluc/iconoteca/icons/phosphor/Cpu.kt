package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Cpu: ImageVector
    get() {
        if (_Cpu != null) {
            return _Cpu!!
        }
        _Cpu = ImageVector.Builder(
            name = "Cpu",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112f, 112f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(32f)
                horizontalLineTo(112f)
                close()
                moveToRelative(128f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(216f)
                verticalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(160f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(216f)
                horizontalLineTo(112f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(216f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(160f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(40f)
                verticalLineTo(112f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(40f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 56f, 40f)
                horizontalLineTo(96f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(40f)
                horizontalLineToRelative(32f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(40f)
                horizontalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineTo(96f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(216f)
                verticalLineToRelative(32f)
                horizontalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, true, 240f, 152f)
                close()
                moveToRelative(-80f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                close()
            }
        }.build()
        return _Cpu!!
    }

@Suppress("ObjectPropertyName")
private var _Cpu: ImageVector? = null
