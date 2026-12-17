package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Briefcase: ImageVector
    get() {
        if (_Briefcase != null) {
            return _Briefcase!!
        }
        _Briefcase = ImageVector.Builder(
            name = "Briefcase",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 118.31f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(118.31f)
                horizontalLineToRelative(0f)
                arcTo(191.14f, 191.14f, 0f, false, false, 128f, 144f)
                arcTo(191.08f, 191.08f, 0f, false, false, 224f, 118.31f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(104f, 112f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(112f)
                arcTo(8f, 8f, 0f, false, true, 104f, 112f)
                close()
                moveTo(232f, 72f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, true, 40f, 56f)
                horizontalLineTo(80f)
                verticalLineTo(48f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, -24f)
                horizontalLineToRelative(48f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, 24f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(40f)
                arcTo(16f, 16f, 0f, false, true, 232f, 72f)
                close()
                moveTo(96f, 56f)
                horizontalLineToRelative(64f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                close()
                moveTo(40f, 72f)
                verticalLineToRelative(41.62f)
                arcTo(184.07f, 184.07f, 0f, false, false, 128f, 136f)
                arcToRelative(184f, 184f, 0f, false, false, 88f, -22.39f)
                verticalLineTo(72f)
                close()
                moveTo(216f, 200f)
                verticalLineTo(131.63f)
                arcTo(200.25f, 200.25f, 0f, false, true, 128f, 152f)
                arcToRelative(200.19f, 200.19f, 0f, false, true, -88f, -20.36f)
                verticalLineTo(200f)
                horizontalLineTo(216f)
                close()
            }
        }.build()
        return _Briefcase!!
    }

@Suppress("ObjectPropertyName")
private var _Briefcase: ImageVector? = null
