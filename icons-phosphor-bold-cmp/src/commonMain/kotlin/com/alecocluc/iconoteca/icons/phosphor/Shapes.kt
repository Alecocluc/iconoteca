package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Shapes: ImageVector
    get() {
        if (_Shapes != null) {
            return _Shapes!!
        }
        _Shapes = ImageVector.Builder(
            name = "Shapes",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(71.49f, 60.55f)
                arcToRelative(12f, 12f, 0f, false, false, -23f, 0f)
                lineToRelative(-36f, 120f)
                arcTo(12f, 12f, 0f, false, false, 24f, 196f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 11.49f, -15.45f)
                close()
                moveTo(40.13f, 172f)
                lineTo(60f, 105.76f)
                lineTo(79.87f, 172f)
                close()
                moveTo(212f, 74f)
                arcToRelative(54f, 54f, 0f, true, false, -54f, 54f)
                arcTo(54.06f, 54.06f, 0f, false, false, 212f, 74f)
                close()
                moveToRelative(-84f, 0f)
                arcToRelative(30f, 30f, 0f, true, true, 30f, 30f)
                arcTo(30f, 30f, 0f, false, true, 128f, 74f)
                close()
                moveToRelative(96f, 70f)
                horizontalLineTo(136f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(88f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(156f)
                arcTo(12f, 12f, 0f, false, false, 224f, 144f)
                close()
                moveToRelative(-12f, 52f)
                horizontalLineTo(148f)
                verticalLineTo(168f)
                horizontalLineToRelative(64f)
                close()
            }
        }.build()
        return _Shapes!!
    }

@Suppress("ObjectPropertyName")
private var _Shapes: ImageVector? = null
