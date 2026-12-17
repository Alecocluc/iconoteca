package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HouseLine: ImageVector
    get() {
        if (_HouseLine != null) {
            return _HouseLine!!
        }
        _HouseLine = ImageVector.Builder(
            name = "HouseLine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 115.54f)
                verticalLineTo(216f)
                horizontalLineTo(152f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(56f)
                horizontalLineTo(40f)
                verticalLineTo(115.54f)
                arcToRelative(8f, 8f, 0f, false, true, 2.62f, -5.92f)
                lineToRelative(80f, -75.54f)
                arcToRelative(8f, 8f, 0f, false, true, 10.77f, 0f)
                lineToRelative(80f, 75.54f)
                arcTo(8f, 8f, 0f, false, true, 216f, 115.54f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 208f)
                horizontalLineTo(224f)
                verticalLineTo(115.55f)
                arcToRelative(16f, 16f, 0f, false, false, -5.17f, -11.78f)
                lineToRelative(-80f, -75.48f)
                arcToRelative(1.14f, 1.14f, 0f, false, true, -0.11f, -0.11f)
                arcToRelative(16f, 16f, 0f, false, false, -21.53f, 0f)
                lineToRelative(-0.11f, 0.11f)
                lineTo(37.17f, 103.77f)
                arcTo(16f, 16f, 0f, false, false, 32f, 115.55f)
                verticalLineTo(208f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(48f, 115.55f)
                lineToRelative(0.11f, -0.1f)
                lineTo(128f, 40f)
                lineToRelative(79.9f, 75.43f)
                lineToRelative(0.11f, 0.1f)
                verticalLineTo(208f)
                horizontalLineTo(160f)
                verticalLineTo(160f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(112f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(48f)
                horizontalLineTo(48f)
                close()
                moveTo(144f, 208f)
                horizontalLineTo(112f)
                verticalLineTo(160f)
                horizontalLineToRelative(32f)
                close()
            }
        }.build()
        return _HouseLine!!
    }

@Suppress("ObjectPropertyName")
private var _HouseLine: ImageVector? = null
