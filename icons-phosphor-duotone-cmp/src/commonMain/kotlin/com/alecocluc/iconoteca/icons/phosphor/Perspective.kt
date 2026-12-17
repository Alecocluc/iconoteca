package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Perspective: ImageVector
    get() {
        if (_Perspective != null) {
            return _Perspective!!
        }
        _Perspective = ImageVector.Builder(
            name = "Perspective",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 48f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -9.43f, 7.87f)
                lineToRelative(-160f, -29.09f)
                arcTo(8f, 8f, 0f, false, true, 40f, 178.91f)
                verticalLineTo(77.09f)
                arcToRelative(8f, 8f, 0f, false, true, 6.57f, -7.87f)
                lineToRelative(160f, -29.09f)
                arcTo(8f, 8f, 0f, false, true, 216f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 120f)
                horizontalLineTo(224f)
                verticalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, false, -18.86f, -15.74f)
                lineToRelative(-160f, 29.09f)
                arcTo(16f, 16f, 0f, false, false, 32f, 77.09f)
                verticalLineTo(120f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(32f)
                verticalLineToRelative(42.91f)
                arcToRelative(16f, 16f, 0f, false, false, 13.14f, 15.74f)
                lineToRelative(160f, 29.09f)
                arcTo(16.47f, 16.47f, 0f, false, false, 208f, 224f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(136f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(48f, 77.09f)
                lineTo(208f, 48f)
                verticalLineToRelative(72f)
                horizontalLineTo(48f)
                close()
                moveTo(208f, 208f)
                lineTo(48f, 178.91f)
                verticalLineTo(136f)
                horizontalLineTo(208f)
                close()
            }
        }.build()
        return _Perspective!!
    }

@Suppress("ObjectPropertyName")
private var _Perspective: ImageVector? = null
