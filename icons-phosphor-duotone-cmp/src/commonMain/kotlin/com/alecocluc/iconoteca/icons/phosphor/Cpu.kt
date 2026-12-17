package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Cpu: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 48f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 200f, 48f)
                close()
                moveTo(152f, 152f)
                horizontalLineTo(104f)
                verticalLineTo(104f)
                horizontalLineToRelative(48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 96f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(104f)
                arcTo(8f, 8f, 0f, false, false, 152f, 96f)
                close()
                moveToRelative(-8f, 48f)
                horizontalLineTo(112f)
                verticalLineTo(112f)
                horizontalLineToRelative(32f)
                close()
                moveToRelative(88f, 0f)
                horizontalLineTo(216f)
                verticalLineTo(112f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(216f)
                verticalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(160f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(40f)
                horizontalLineTo(112f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(40f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 56f)
                verticalLineTo(96f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(40f)
                verticalLineToRelative(32f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(40f)
                verticalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(96f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(216f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(216f)
                horizontalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(160f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-32f, 56f)
                horizontalLineTo(56f)
                verticalLineTo(56f)
                horizontalLineTo(200f)
                verticalLineToRelative(95.87f)
                reflectiveCurveToRelative(0f, 0.09f, 0f, 0.13f)
                reflectiveCurveToRelative(0f, 0.09f, 0f, 0.13f)
                verticalLineTo(200f)
                close()
            }
        }.build()
        return _Cpu!!
    }

@Suppress("ObjectPropertyName")
private var _Cpu: ImageVector? = null
