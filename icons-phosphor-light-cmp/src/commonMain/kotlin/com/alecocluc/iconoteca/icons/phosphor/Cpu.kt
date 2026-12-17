package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Cpu: ImageVector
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
                moveTo(152f, 98f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(104f)
                arcTo(6f, 6f, 0f, false, false, 152f, 98f)
                close()
                moveToRelative(-6f, 48f)
                horizontalLineTo(110f)
                verticalLineTo(110f)
                horizontalLineToRelative(36f)
                close()
                moveToRelative(86f, 0f)
                horizontalLineTo(214f)
                verticalLineTo(110f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(214f)
                verticalLineTo(56f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(158f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(42f)
                horizontalLineTo(110f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(42f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 56f)
                verticalLineTo(98f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(42f)
                verticalLineToRelative(36f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(42f)
                verticalLineToRelative(42f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(98f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(214f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(214f)
                horizontalLineToRelative(42f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(158f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(-30f, 54f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _Cpu!!
    }

@Suppress("ObjectPropertyName")
private var _Cpu: ImageVector? = null
