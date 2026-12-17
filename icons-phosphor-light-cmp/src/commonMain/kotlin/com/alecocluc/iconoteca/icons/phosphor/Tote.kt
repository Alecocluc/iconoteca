package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Tote: ImageVector
    get() {
        if (_Tote != null) {
            return _Tote!!
        }
        _Tote = ImageVector.Builder(
            name = "Tote",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.47f, 70.73f)
                arcTo(14.09f, 14.09f, 0f, false, false, 223.92f, 66f)
                horizontalLineTo(174f)
                verticalLineTo(64f)
                arcToRelative(46f, 46f, 0f, false, false, -92f, 0f)
                verticalLineToRelative(2f)
                horizontalLineTo(32.08f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 15.64f)
                lineToRelative(14.25f, 120f)
                arcToRelative(14.06f, 14.06f, 0f, false, false, 14f, 12.36f)
                horizontalLineTo(209.67f)
                arcToRelative(14.06f, 14.06f, 0f, false, false, 14f, -12.36f)
                lineToRelative(14.25f, -120f)
                arcTo(14f, 14f, 0f, false, false, 234.47f, 70.73f)
                close()
                moveTo(94f, 64f)
                arcToRelative(34f, 34f, 0f, false, true, 68f, 0f)
                verticalLineToRelative(2f)
                horizontalLineTo(94f)
                close()
                moveTo(211.73f, 200.23f)
                arcToRelative(2f, 2f, 0f, false, true, -2.06f, 1.77f)
                horizontalLineTo(46.33f)
                arcToRelative(2f, 2f, 0f, false, true, -2.06f, -1.77f)
                lineTo(30f, 80.23f)
                arcToRelative(1.92f, 1.92f, 0f, false, true, 0.49f, -1.53f)
                arcToRelative(2.07f, 2.07f, 0f, false, true, 1.58f, -0.7f)
                horizontalLineTo(82f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(78f)
                horizontalLineToRelative(68f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(78f)
                horizontalLineToRelative(49.92f)
                arcToRelative(2.07f, 2.07f, 0f, false, true, 1.58f, 0.7f)
                arcToRelative(1.92f, 1.92f, 0f, false, true, 0.49f, 1.53f)
                close()
            }
        }.build()
        return _Tote!!
    }

@Suppress("ObjectPropertyName")
private var _Tote: ImageVector? = null
