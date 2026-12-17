package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Brandy: ImageVector
    get() {
        if (_Brandy != null) {
            return _Brandy!!
        }
        _Brandy = ImageVector.Builder(
            name = "Brandy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 88f)
                horizontalLineToRelative(0f)
                arcToRelative(91.67f, 91.67f, 0f, false, false, -14.88f, -50.18f)
                arcTo(4f, 4f, 0f, false, false, 201.77f, 36f)
                horizontalLineTo(54.23f)
                arcToRelative(4f, 4f, 0f, false, false, -3.35f, 1.82f)
                arcTo(91.67f, 91.67f, 0f, false, false, 36f, 88f)
                horizontalLineToRelative(0f)
                arcToRelative(92.11f, 92.11f, 0f, false, false, 88f, 91.91f)
                verticalLineTo(220f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(132f)
                verticalLineTo(179.91f)
                arcTo(92.11f, 92.11f, 0f, false, false, 220f, 88f)
                close()
                moveTo(56.43f, 44f)
                horizontalLineTo(199.57f)
                arcToRelative(83.5f, 83.5f, 0f, false, true, 12.32f, 40f)
                horizontalLineTo(44.11f)
                arcTo(83.5f, 83.5f, 0f, false, true, 56.43f, 44f)
                close()
                moveTo(128f, 172f)
                arcTo(84.1f, 84.1f, 0f, false, true, 44.1f, 92f)
                horizontalLineTo(211.9f)
                arcTo(84.1f, 84.1f, 0f, false, true, 128f, 172f)
                close()
            }
        }.build()
        return _Brandy!!
    }

@Suppress("ObjectPropertyName")
private var _Brandy: ImageVector? = null
