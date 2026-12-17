package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Perspective: ImageVector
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
                moveTo(240f, 116f)
                horizontalLineTo(228f)
                verticalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, false, -23.58f, -19.67f)
                lineToRelative(-160f, 29.09f)
                arcTo(20f, 20f, 0f, false, false, 28f, 77.09f)
                verticalLineTo(116f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(28f)
                verticalLineToRelative(38.91f)
                arcToRelative(20f, 20f, 0f, false, false, 16.42f, 19.67f)
                lineToRelative(160f, 29.09f)
                arcTo(20f, 20f, 0f, false, false, 228f, 208f)
                verticalLineTo(140f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(52f, 80.43f)
                lineTo(204f, 52.8f)
                verticalLineTo(116f)
                horizontalLineTo(52f)
                close()
                moveTo(204f, 203.2f)
                lineTo(52f, 175.57f)
                verticalLineTo(140f)
                horizontalLineTo(204f)
                close()
            }
        }.build()
        return _Perspective!!
    }

@Suppress("ObjectPropertyName")
private var _Perspective: ImageVector? = null
