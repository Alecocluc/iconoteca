package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Hash: ImageVector
    get() {
        if (_Hash != null) {
            return _Hash!!
        }
        _Hash = ImageVector.Builder(
            name = "Hash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(165.82f, 96f)
                lineToRelative(-11.64f, 64f)
                horizontalLineToRelative(-64f)
                lineToRelative(11.64f, -64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 88f)
                horizontalLineTo(175.4f)
                lineToRelative(8.47f, -46.57f)
                arcToRelative(8f, 8f, 0f, false, false, -15.74f, -2.86f)
                lineToRelative(-9f, 49.43f)
                horizontalLineTo(111.4f)
                lineToRelative(8.47f, -46.57f)
                arcToRelative(8f, 8f, 0f, false, false, -15.74f, -2.86f)
                lineTo(95.14f, 88f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(92.23f)
                lineTo(83.5f, 152f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(80.6f)
                lineToRelative(-8.47f, 46.57f)
                arcToRelative(8f, 8f, 0f, false, false, 6.44f, 9.3f)
                arcTo(7.79f, 7.79f, 0f, false, false, 80f, 224f)
                arcToRelative(8f, 8f, 0f, false, false, 7.86f, -6.57f)
                lineToRelative(9f, -49.43f)
                horizontalLineTo(144.6f)
                lineToRelative(-8.47f, 46.57f)
                arcToRelative(8f, 8f, 0f, false, false, 6.44f, 9.3f)
                arcTo(7.79f, 7.79f, 0f, false, false, 144f, 224f)
                arcToRelative(8f, 8f, 0f, false, false, 7.86f, -6.57f)
                lineToRelative(9f, -49.43f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(163.77f)
                lineToRelative(8.73f, -48f)
                horizontalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-76.5f, 64f)
                horizontalLineTo(99.77f)
                lineToRelative(8.73f, -48f)
                horizontalLineToRelative(47.73f)
                close()
            }
        }.build()
        return _Hash!!
    }

@Suppress("ObjectPropertyName")
private var _Hash: ImageVector? = null
