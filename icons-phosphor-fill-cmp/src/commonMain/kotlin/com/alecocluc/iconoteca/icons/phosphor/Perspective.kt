package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Perspective: ImageVector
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
            ) {
                moveTo(224f, 120f)
                horizontalLineTo(32f)
                verticalLineTo(77.09f)
                arcTo(16f, 16f, 0f, false, true, 45.14f, 61.35f)
                lineToRelative(160f, -29.09f)
                arcTo(16f, 16f, 0f, false, true, 224f, 48f)
                close()
                moveTo(32f, 178.91f)
                arcToRelative(16f, 16f, 0f, false, false, 13.14f, 15.74f)
                lineToRelative(160f, 29.09f)
                arcTo(16.47f, 16.47f, 0f, false, false, 208f, 224f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(136f)
                horizontalLineTo(32f)
                close()
                moveTo(240f, 120f)
                horizontalLineTo(224f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(16f, 120f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(32f)
                verticalLineTo(120f)
                close()
            }
        }.build()
        return _Perspective!!
    }

@Suppress("ObjectPropertyName")
private var _Perspective: ImageVector? = null
